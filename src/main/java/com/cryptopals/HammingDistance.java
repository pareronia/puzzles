package com.cryptopals;

import java.util.stream.IntStream;

public final class HammingDistance {

    public static int between(final byte[] lhs, final byte[] rhs) {
        if (lhs.length != rhs.length) {
            throw new IllegalArgumentException();
        }
        return IntStream.range(0, lhs.length).map(i -> {
        	final int n = lhs[i] ^ rhs[i];
			return Integer.bitCount(n);
		}).sum();
    }
}
