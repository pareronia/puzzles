package io.github.autumncodewalk;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

/**
 * <a href="https://autumncodewalk.github.io/problem/0/1/">Autumn Code Walk - Problem 1</a>
 */
public final class Problem01 extends ProblemBase {

    private Problem01(final boolean debug) {
        super(debug);
    }

    @Override
    public long solve(final List<String> input) {
        return IntStream.range(0, input.size())
                .mapToLong(i -> (i + 1) * shortestCompressed(input.get(i)))
                .sum();
    }

    private long shortestCompressed(final String line) {
        final Map<String, Long> round1 = round1(line);
        long sz = round1.keySet().stream().mapToLong(k -> round1.get(k) * k.length()).sum();
        sz = Math.max(sz, 2);
        final long totalSaved =
                round1.entrySet().stream()
                        .filter(e -> !(e.getValue() == 1 && e.getKey().length() == 2))
                        .mapToLong(e -> -((e.getValue() - 1) * e.getKey().length() - e.getValue()))
                        .sorted()
                        .limit(26)
                        .map(n -> -n)
                        .sum();
        final long sz2 = sz - totalSaved + 2;
        final long ans = sz2 < sz ? sz2 : sz;
        log("%s (%d -> %d -> %d)".formatted(round1, line.length(), sz, ans));
        return ans;
    }

    private Map<String, Long> round1(final String line) {
        final Map<String, Long> map = new HashMap<>();
        int cnt = 1;
        for (int i = 0; i < line.length(); i++) {
            if (i == line.length() - 1 || line.charAt(i) != line.charAt(i + 1)) {
                map.merge("%s%d".formatted(line.charAt(i), cnt), 1L, Long::sum);
                cnt = 1;
            } else {
                cnt++;
            }
        }
        return map;
    }

    public static void main(final String[] args) throws Exception {
        final Problem01 test = new Problem01(true);
        test.runSample(TEST1, 30);
        test.runSample(TEST2, 7);
        test.runSample(TEST3, 15);
        new Problem01(false).run();
    }

    private static final String TEST1 =
            """
            A
            BBCCBBCCBBCCBBCC
            """;

    private static final String TEST2 =
            new StringBuilder().repeat("A", 1000).append("ZZ").toString();
    // A3B2S10A3S10A3S10
    private static final String TEST3 =
            new StringBuilder()
                    .repeat("A", 3)
                    .repeat("B", 2)
                    .repeat("S", 10)
                    .repeat("A", 3)
                    .repeat("S", 10)
                    .repeat("A", 3)
                    .repeat("S", 10)
                    .toString();
}
