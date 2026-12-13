package io.github.autumncodewalk;

import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * <a href="https://autumncodewalk.github.io/problem/0/0/">Autumn Code Walk - Problem 0</a>
 */
public final class Problem00 extends ProblemBase {

    private Problem00(final boolean debug) {
        super(debug);
    }

    @Override
    public long solve(final List<String> input) {
        final NavigableMap<Integer, Integer> map = new TreeMap<>();
        final String hay = buildMap(input.getFirst(), map);
        return input.subList(1, input.size()).stream()
                .mapToInt(hay::indexOf)
                .mapToLong(idx -> idx > -1 ? map.floorEntry(idx).getValue() : -1)
                .sum();
    }

    private String buildMap(final String input, final NavigableMap<Integer, Integer> map) {
        final String haystack = input + " ";
        final StringBuilder hay = new StringBuilder();
        map.put(0, 0);
        int i = 0;
        int cnt = 1;
        while (true) {
            final int i2 = haystack.indexOf(' ', i);
            if (i2 == -1) {
                break;
            }
            hay.append(haystack.substring(i, i2));
            map.put(hay.length(), cnt);
            cnt++;
            i = i2 + 1;
        }
        return hay.toString();
    }

    public static void main(final String[] args) throws Exception {
        new Problem00(true).runSample(TEST, 12);
        new Problem00(false).run();
    }

    private static final String TEST =
            """
            the quick brown fox jumps over the lazy dog
            quic
            sover
            dog
            deer
            """;
}
