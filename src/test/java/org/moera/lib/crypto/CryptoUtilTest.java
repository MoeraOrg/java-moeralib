package org.moera.lib.crypto;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Security;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;
import java.util.HexFormat;

import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECPrivateKeySpec;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CryptoUtilTest {

    private static final byte[] PRIVATE_KEY = HexFormat.of().parseHex(
        "0000000000000000000000000000000000000000000000000000000000000001"
    );

    private static final byte[] PUBLIC_KEY = HexFormat.of().parseHex(
        "79be667ef9dcbbac55a06295ce870b07029bfcdb2dce28d959f2815b16f81798"
        + "483ada7726a3c4655da4fbfc0e1108a8fd17b448a68554199c47d08ffb10d4b8"
    );

    private static boolean providerAdded;

    @BeforeAll
    static void registerProvider() {
        providerAdded = Security.addProvider(new BouncyCastleProvider()) != -1;
    }

    @AfterAll
    static void unregisterProvider() {
        if (providerAdded) {
            Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME);
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 63, 65, 128})
    void rejectsIncorrectPublicKeyLength(int length) {
        byte[] bytes = Arrays.copyOf(PUBLIC_KEY, length);

        assertThrows(CryptoException.class, () -> CryptoUtil.rawToPublicKey(bytes));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 31, 33, 64})
    void rejectsIncorrectPrivateKeyLength(int length) {
        byte[] bytes = new byte[length];
        if (length > 0) {
            bytes[length - 1] = 1;
        }

        assertThrows(CryptoException.class, () -> CryptoUtil.rawToPrivateKey(bytes));
    }

    @Test
    void rejectsNullPublicKey() {
        assertThrows(CryptoException.class, () -> CryptoUtil.rawToPublicKey(null));
    }

    @Test
    void rejectsNullPrivateKey() {
        assertThrows(CryptoException.class, () -> CryptoUtil.rawToPrivateKey(null));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 255})
    void wrapsInvalidPublicPointErrors(int value) {
        byte[] bytes = new byte[64];
        Arrays.fill(bytes, (byte) value);

        assertThrows(CryptoException.class, () -> CryptoUtil.rawToPublicKey(bytes));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "0000000000000000000000000000000000000000000000000000000000000000",
        "fffffffffffffffffffffffffffffffebaaedce6af48a03bbfd25e8cd0364141",
        "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff"
    })
    void wrapsInvalidPrivateScalarErrors(String hex) {
        byte[] bytes = HexFormat.of().parseHex(hex);

        assertThrows(CryptoException.class, () -> CryptoUtil.rawToPrivateKey(bytes));
    }

    @Test
    void roundTripsValidRawKeys() {
        assertArrayEquals(PRIVATE_KEY, CryptoUtil.rawPrivateKey(CryptoUtil.rawToPrivateKey(PRIVATE_KEY)));
        assertArrayEquals(PUBLIC_KEY, CryptoUtil.rawPublicKey(CryptoUtil.rawToPublicKey(PUBLIC_KEY)));
    }

    @Test
    void acceptsLargestValidPrivateScalar() {
        byte[] bytes = HexFormat.of().parseHex("fffffffffffffffffffffffffffffffebaaedce6af48a03bbfd25e8cd0364140");
        ECPrivateKey privateKey = CryptoUtil.rawToPrivateKey(bytes);
        byte[] message = new byte[] {1, 2, 3};

        assertArrayEquals(bytes, CryptoUtil.rawPrivateKey(privateKey));
        assertTrue(CryptoUtil.verifySignature(
            message, CryptoUtil.sign(message, privateKey), CryptoUtil.privateToPublicKey(privateKey)
        ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"secp256r1", "secp384r1"})
    void rejectsOtherCurvesWhenDerivingPublicKey(String curve) throws GeneralSecurityException {
        ECPrivateKey key = (ECPrivateKey) KeyFactory.getInstance("EC", "BC").generatePrivate(
            new ECPrivateKeySpec(BigInteger.ONE, ECNamedCurveTable.getParameterSpec(curve))
        );

        assertThrows(CryptoException.class, () -> CryptoUtil.privateToPublicKey(key));
    }

    @Test
    void derivesPublicKeyOnSecp256k1() {
        ECPrivateKey key = CryptoUtil.rawToPrivateKey(PRIVATE_KEY);

        assertArrayEquals(PUBLIC_KEY, CryptoUtil.rawPublicKey(CryptoUtil.privateToPublicKey(key)));
    }

    @Test
    void acceptsExplicitSecp256k1Parameters() throws GeneralSecurityException {
        ECParameterSpec named = CryptoUtil.rawToPrivateKey(PRIVATE_KEY).getParams();
        ECParameterSpec explicit = new ECParameterSpec(
            named.getCurve(), named.getGenerator(), named.getOrder(), named.getCofactor()
        );
        ECPrivateKey key = (ECPrivateKey) KeyFactory.getInstance("EC", "BC").generatePrivate(
            new java.security.spec.ECPrivateKeySpec(BigInteger.ONE, explicit)
        );

        assertEquals(BigInteger.ONE, key.getS());
        assertArrayEquals(PUBLIC_KEY, CryptoUtil.rawPublicKey(CryptoUtil.privateToPublicKey(key)));
    }

    @ParameterizedTest
    @ValueSource(strings = {"generator", "order", "cofactor"})
    void rejectsAlteredDomainParameters(String parameter) throws GeneralSecurityException {
        ECParameterSpec standard = CryptoUtil.rawToPrivateKey(PRIVATE_KEY).getParams();
        ECPoint generator = standard.getGenerator();
        BigInteger order = standard.getOrder();
        int cofactor = standard.getCofactor();
        switch (parameter) {
            case "generator" -> generator = new ECPoint(
                generator.getAffineX(),
                ((ECFieldFp) standard.getCurve().getField()).getP().subtract(generator.getAffineY())
            );
            case "order" -> order = order.add(BigInteger.ONE);
            case "cofactor" -> cofactor++;
            default -> throw new IllegalArgumentException(parameter);
        }
        ECParameterSpec altered = new ECParameterSpec(standard.getCurve(), generator, order, cofactor);
        ECPrivateKey key = (ECPrivateKey) KeyFactory.getInstance("EC", "BC").generatePrivate(
            new java.security.spec.ECPrivateKeySpec(BigInteger.ONE, altered)
        );

        assertThrows(CryptoException.class, () -> CryptoUtil.privateToPublicKey(key));
    }

}
