package com.cryptopals;

import java.util.Arrays;
import java.util.stream.IntStream;

public final class Xor {

    public static byte[] fixed(final byte[] lhs, final byte[] rhs) {
        if (lhs.length != rhs.length) {
            throw new IllegalArgumentException();
        }
        final byte[] ans = new byte[lhs.length];
        IntStream.range(0, lhs.length).forEach(i -> ans[i] = (byte) (lhs[i] ^ rhs[i]));
        return ans;
    }

    public static byte[] singleByte(final byte[] lhs, final byte b) {
        final byte[] rhs = new byte[lhs.length];
        Arrays.fill(rhs, b);
        return fixed(lhs, rhs);
    }

    public static byte[] repeating(final byte[] bytes, final byte[] rhs) {
        final byte[] ans = new byte[bytes.length];
        IntStream.range(0, bytes.length)
                .forEach(i -> ans[i] = (byte) (bytes[i] ^ rhs[i % rhs.length]));
        return ans;
    }
}
