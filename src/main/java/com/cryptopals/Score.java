package com.cryptopals;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

import java.util.Map;
import java.util.stream.IntStream;

public final class Score {

    public static long score(final byte[] bytes) {
        final Map<Byte, Long> hist =
                IntStream.range(0, bytes.length)
                        .boxed()
                        .collect(groupingBy(j -> bytes[j], counting()));
        return hist.keySet().stream()
                .filter(
                        k ->
                                Character.isAlphabetic(k.intValue())
                                        || Character.isWhitespace(k.intValue()))
                .mapToLong(hist::get)
                .sum();
    }
}
