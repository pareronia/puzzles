package com.tomdalling.toms_data_onion;

import java.util.stream.IntStream;

final class Layer4Handler {

    private Layer4Handler() {}

    private static final String HEADER = "==[ Layer 4/6: ";
    private static final String DASHES = "----------------------------------------------------";
    private static final int KEYSIZE = 32;

    public static byte[] handle(final byte[] bytes) {
        final byte[] key1 = getKey(bytes, HEADER, 0);
        for (int i = 0; i < bytes.length - KEYSIZE; i += KEYSIZE) {
            if (find(bytes, i, repeat('-', key1.length), key1)) {
                return extractEncryptionKey(bytes, i, key1);
            }
        }
        throw new IllegalArgumentException();
    }

    private static byte[] extractEncryptionKey(final byte[] bytes, final int i, final byte[] key1) {
        final int size1 = key1.length;
        final int size2 = DASHES.length() - (KEYSIZE - 1) - size1;
        final int size3 = KEYSIZE - size1 - size2;
        final byte[] key2 = getKey(bytes, repeat('-', size2), i + size1);
        final byte[] key3 = getKey(bytes, repeat('-', size3), i - size3);
        final byte[] key = new byte[KEYSIZE];
        System.arraycopy(key1, 0, key, 0, size1);
        System.arraycopy(key2, 0, key, size1, size2);
        System.arraycopy(key3, 0, key, size1 + size2, size3);
        for (int j = 0; j < bytes.length; j++) {
            bytes[j] = (byte) (bytes[j] ^ key[j % KEYSIZE]);
        }
        return bytes;
    }

    static boolean find(
            final byte[] encrypted, final int start, final String match, final byte[] key) {
        return IntStream.range(start, start + match.length())
                .allMatch(
                        j -> {
                            final char decrypted = (char) (encrypted[j] ^ key[j % KEYSIZE]);
                            return decrypted == match.charAt(j % KEYSIZE);
                        });
    }

    static byte[] getKey(final byte[] encrypted, final String match, final int start) {
        final byte[] key = new byte[match.length()];
        for (int i = 0; i < match.length(); i++) {
            key[i] = (byte) ((char) encrypted[start + i] ^ match.charAt(i));
        }
        return key;
    }

    private static String repeat(final char ch, final int size) {
        return new StringBuilder().repeat(ch, size).toString();
    }
}
