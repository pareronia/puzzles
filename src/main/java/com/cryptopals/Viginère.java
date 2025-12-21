package com.cryptopals;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toMap;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class Viginère {

    public static byte[] decode(final byte[] encoded) {
        final Map<Integer, Integer> hdMap =
                IntStream.rangeClosed(2, 40)
                        .boxed()
                        .collect(toMap(ks -> ks, ks -> normalizedHammingDistance(encoded, ks)));
        final int best = hdMap.values().stream().mapToInt(Integer::intValue).min().getAsInt();
        final List<Integer> bestks =
                hdMap.keySet().stream().filter(ks -> hdMap.get(ks) == best).toList();
        long bestDecoded = 0;
        byte[] bBestDecoded = null;
        for (final int ks : bestks) {
            final List<byte[]> blocks = new ArrayList<>();
            for (int i = 0; i < ks; i++) {
                final byte[] block = new byte[encoded.length / ks];
                for (int j = 0; j < block.length; j++) {
                    block[j] = encoded[i + j * ks];
                }
                blocks.add(block);
            }
            final List<Integer> cand = new ArrayList<>();
            for (final byte[] block : blocks) {
                cand.add(
                        IntStream.rangeClosed(0, 255)
                                .boxed()
                                .max(
                                        comparing(
                                                i -> {
                                                    final byte b = (byte) i.intValue();
                                                    return Score.score(Xor.singleByte(block, b));
                                                }))
                                .get());
            }
            final String cands = cand.stream().map(Character::toString).collect(joining());
            final byte[] decoded =
                    Xor.repeating(encoded, cands.getBytes(StandardCharsets.US_ASCII));
            final long score = Score.score(decoded);
            if (score > bestDecoded) {
                bestDecoded = score;
                bBestDecoded = decoded;
            }
        }
        return bBestDecoded;
    }

    private static int normalizedHammingDistance(final byte[] bytes, final int ks) {
        final int hd =
                IntStream.range(0, 4)
                        .map(
                                i -> {
                                    final byte[] a1 =
                                            Arrays.copyOfRange(bytes, i * ks, i * ks + ks);
                                    final byte[] a2 =
                                            Arrays.copyOfRange(bytes, i * ks + ks, i * ks + 2 * ks);
                                    return HammingDistance.between(a1, a2);
                                })
                        .sum();
        return hd / 4 / ks;
    }
}
