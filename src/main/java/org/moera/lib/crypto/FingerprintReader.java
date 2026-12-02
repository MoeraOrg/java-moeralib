package org.moera.lib.crypto;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import org.moera.lib.util.Util;

/**
 * The {@code FingerprintReader} class is responsible for deserializing fingerprint data
 * from a byte array input stream.
 * <p>
 * This class is not intended to be used directly. Use {@link CryptoUtil} methods instead.
 */
public class FingerprintReader implements AutoCloseable {

    private final ByteArrayInputStream in;

    FingerprintReader(byte[] input) {
        in = new ByteArrayInputStream(input);
    }

    private int readUnsignedByte() {
        int value = in.read();
        if (value < 0) {
            throw new FingerprintException("unexpected end of fingerprint");
        }
        return value;
    }

    private Boolean readBoolean() {
        int value = readUnsignedByte();
        if (value == 0xff) {
            return null;
        } else {
            return value != 0;
        }
    }

    private Long readNumber() {
        int lower = readUnsignedByte();
        int len;
        switch (lower) {
            case 0xfc:
                len = 2;
                break;
            case 0xfd:
                len = 4;
                break;
            case 0xfe:
                len = 8;
                break;
            case 0xff:
                return null;
            default:
                return (long) lower;
        }
        long value = 0;
        int shift = 0;
        for (int i = 0; i < len; i++) {
            value |= (long) readUnsignedByte() << shift;
            shift += 8;
        }
        return value;
    }

    private String readString() {
        byte[] bytes = readBytes();
        return bytes != null ? new String(bytes, StandardCharsets.UTF_8) : null;
    }

    private byte[] readBytes() {
        Long len = readNumber();
        if (len == null) {
            return null;
        }
        if (len < 0 || len > in.available()) {
            throw new FingerprintException("incorrect length");
        }
        byte[] bytes = new byte[len.intValue()];
        in.read(bytes, 0, bytes.length);
        return bytes;
    }

    private Object read(Object schema) {
        if (schema.equals("boolean")) {
            return readBoolean();
        } else if (schema.equals("byte")) {
            Long l = readNumber();
            return l != null ? l.byteValue() : null;
        } else if (schema.equals("short")) {
            Long l = readNumber();
            return l != null ? l.shortValue() : null;
        } else if (schema.equals("int")) {
            Long l = readNumber();
            return l != null ? l.intValue() : null;
        } else if (schema.equals("long")) {
            return readNumber();
        } else if (schema.equals("Timestamp")) {
            return Util.toTimestamp(readNumber());
        } else if (schema.equals("String")) {
            return readString();
        } else if (schema.equals("byte[]")) {
            return readBytes();
        } else if (schema.equals("InetAddress")) {
            try {
                byte[] bytes = readBytes();
                return bytes != null ? InetAddress.getByAddress(bytes) : null;
            } catch (UnknownHostException e) {
                throw new FingerprintException("incorrect inet address", e);
            }
        } else if (schema instanceof String type && type.endsWith("[]")) {
            byte[] bytes = readBytes();
            if (bytes == null) {
                return null;
            }
            List<Object> list = new ArrayList<>();
            String elementType = type.substring(0, type.length() - 2);
            try (FingerprintReader reader = new FingerprintReader(bytes)) {
                while (reader.available() > 0) {
                    list.add(reader.read(elementType));
                }
            }
            return list;
        } else if (schema instanceof FieldWithSchema[]) {
            throw new FingerprintException("nested fingerprint schemas are not supported");
        } else {
            throw new FingerprintException(String.format("unknown field type in the schema: %s", schema));
        }
    }

    public Fingerprint read(Function<Integer, FieldWithSchema[]> schemaProvider) {
        Long version = readNumber();
        if (version == null) {
            return null;
        }

        FieldWithSchema[] schema = schemaProvider.apply(version.intValue());
        if (schema == null) {
            throw new FingerprintException(String.format("no schema for version %d", version));
        }

        Fingerprint fingerprint = new Fingerprint(version.intValue());
        for (FieldWithSchema field : schema) {
            fingerprint.put(field.name(), read(field.schema()));
        }
        return fingerprint;
    }

    public int available() {
        return in.available();
    }

    @Override
    public void close() {
        try {
            in.close();
        } catch (IOException e) {
            throw new CryptoException(e);
        }
    }

}
