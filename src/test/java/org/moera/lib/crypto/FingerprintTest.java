package org.moera.lib.crypto;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class FingerprintTest {

    private static FieldWithSchema[] schema(String type) {
        return new FieldWithSchema[] {new FieldWithSchema("value", type)};
    }

    private static byte[] encode(Object value, String type) {
        Fingerprint fingerprint = new Fingerprint(0);
        fingerprint.put("value", value);
        return CryptoUtil.fingerprint(fingerprint, schema(type));
    }

    @ParameterizedTest
    @ValueSource(longs = {-1, -256, Long.MIN_VALUE})
    void rejectsNegativeNumbers(long value) {
        assertThrows(FingerprintException.class, () -> encode(value, "long"));
    }

    @Test
    void rejectsNegativeVersion() {
        assertThrows(
            FingerprintException.class,
            () -> CryptoUtil.fingerprint(new Fingerprint(-1), new FieldWithSchema[0])
        );
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0000",
        "251, 00fb",
        "252, 00fcfc00",
        "65535, 00fcffff",
        "65536, 00fd00000100",
        "4294967295, 00fdffffffff",
        "4294967296, 00fe0000000001000000",
        "9223372036854775807, 00feffffffffffffff7f"
    })
    void preservesNumberEncoding(long value, String hex) {
        byte[] bytes = HexFormat.of().parseHex(hex);

        assertArrayEquals(bytes, encode(value, "long"));
        RestoredFingerprint restored = CryptoUtil.restoreFingerprint(bytes, schema("long"));
        assertEquals(value, restored.fingerprint().get("value"));
        assertEquals(0, restored.available());
    }

    @ParameterizedTest
    @ValueSource(strings = {"boolean", "long", "String", "byte[]", "String[]"})
    void preservesNullValues(String type) {
        byte[] bytes = new byte[] {0, (byte) 0xff};

        assertArrayEquals(bytes, encode(null, type));
        assertNull(CryptoUtil.restoreFingerprint(bytes, schema(type)).fingerprint().get("value"));
    }

    @Test
    void rejectsMissingVersion() {
        assertThrows(
            FingerprintException.class,
            () -> CryptoUtil.restoreFingerprint(new byte[0], new FieldWithSchema[0])
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "boolean", "byte", "short", "int", "long", "Timestamp", "String", "byte[]", "InetAddress", "long[]", "String[]"
    })
    void rejectsMissingField(String type) {
        assertThrows(FingerprintException.class, () -> CryptoUtil.restoreFingerprint(new byte[] {0}, schema(type)));
    }

    @ParameterizedTest
    @ValueSource(strings = {"00002a", "00ff"})
    void rejectsNestedFingerprintSchemas(String hex) {
        FieldWithSchema[] nestedSchema = new FieldWithSchema[] {new FieldWithSchema("child", schema("long"))};
        byte[] bytes = HexFormat.of().parseHex(hex);

        assertThrows(FingerprintException.class, () -> CryptoUtil.restoreFingerprint(bytes, nestedSchema));
    }

    @ParameterizedTest
    @CsvSource({"252, 2", "253, 4", "254, 8"})
    void rejectsTruncatedNumbers(int marker, int length) {
        byte[] complete = new byte[length + 2];
        complete[1] = (byte) marker;
        for (int size = 2; size < complete.length; size++) {
            byte[] truncated = Arrays.copyOf(complete, size);
            assertThrows(
                FingerprintException.class,
                () -> CryptoUtil.restoreFingerprint(truncated, schema("long")),
                "Encoded number truncated to " + (size - 2) + " bytes"
            );
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"String", "byte[]", "long[]"})
    void rejectsInvalidLengths(String type) {
        for (String hex : List.of("0002", "00fd00000080", "00fe0000000001000000", "00feffffffffffffffff")) {
            byte[] bytes = HexFormat.of().parseHex(hex);
            assertThrows(
                FingerprintException.class,
                () -> CryptoUtil.restoreFingerprint(bytes, schema(type)),
                hex
            );
        }
    }

    @ParameterizedTest
    @CsvSource({
        "long[], 0001fc0100",
        "String[], 0001026162",
        "Timestamp[], 0001feffffffffffffff7f"
    })
    void rejectsElementsCrossingArrayBoundary(String type, String hex) {
        byte[] bytes = HexFormat.of().parseHex(hex);

        assertThrows(FingerprintException.class, () -> CryptoUtil.restoreFingerprint(bytes, schema(type)));
    }

    @Test
    void restoresArraysAndReportsTrailingBytes() {
        byte[] bytes = HexFormat.of().parseHex("000501610262630a0b");

        RestoredFingerprint restored = CryptoUtil.restoreFingerprint(bytes, schema("String[]"));

        assertEquals(List.of("a", "bc"), restored.fingerprint().get("value"));
        assertEquals(2, restored.available());
    }

    @Test
    void restoresEmptyValues() {
        byte[] bytes = new byte[] {0, 0};

        assertEquals("", CryptoUtil.restoreFingerprint(bytes, schema("String")).fingerprint().get("value"));
        assertArrayEquals(
            new byte[0],
            (byte[]) CryptoUtil.restoreFingerprint(bytes, schema("byte[]")).fingerprint().get("value")
        );
        assertEquals(List.of(), CryptoUtil.restoreFingerprint(bytes, schema("long[]")).fingerprint().get("value"));
    }

}
