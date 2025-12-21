package com.cryptopals;

import static java.util.stream.Collectors.joining;

import java.nio.charset.StandardCharsets;
import java.util.stream.IntStream;

public final class Hex {

    public static byte[] getBytes(final String hex) {
        return IntStream.iterate(0, i -> i < hex.length(), i -> i + 2)
                .map(i -> Integer.parseInt(hex.substring(i, i + 2), 16))
                .mapToObj(Character::toString)
                .collect(joining())
                .getBytes(StandardCharsets.US_ASCII);
    }

    public static String toString(final byte[] bytes) {
        return IntStream.range(0, bytes.length)
                .map(i -> bytes[i])
                .mapToObj("%02x"::formatted)
                .collect(joining());
    }
}
