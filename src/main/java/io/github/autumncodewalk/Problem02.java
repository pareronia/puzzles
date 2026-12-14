package io.github.autumncodewalk;

import static java.util.stream.Collectors.toSet;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

/**
 * <a href="https://autumncodewalk.github.io/problem/0/2/">Autumn Code Walk - Problem 2</a>
 */
public final class Problem02 extends ProblemBase {

    private Problem02(final boolean debug) {
        super(debug);
    }

    @Override
    public long solve(final List<String> input) {
        final Map<String, Set<Edge>> graph = buildGraph(input);
        log(graph.size());
        printDegrees(graph);
        log("");
        final Map<String, Set<Edge>> compressed = Compress.compress(graph);
        log(compressed.size());
        printDegrees(compressed);
        log("");
        return MaxTreeDiameter.maxTreeDiameter(compressed);
    }

    @SuppressWarnings("PMD.AvoidInstantiatingObjectsInLoops")
    private Map<String, Set<Edge>> buildGraph(final List<String> input) {
        final Map<String, Set<Edge>> graph = new HashMap<>();
        for (final String line : input) {
            final String[] sp = line.split("\\s--\\s");
            graph.computeIfAbsent(sp[0], k -> new HashSet<>()).add(new Edge(sp[1], 1));
            graph.computeIfAbsent(sp[1], k -> new HashSet<>()).add(new Edge(sp[0], 1));
        }
        return graph;
    }

    private void printDegrees(final Map<String, Set<Edge>> graph) {
        if (!debug) {
            return;
        }
        final long m = graph.entrySet().stream().filter(e -> e.getValue().size() > 2).count();
        log("> 2: %d".formatted(m));
        long s = graph.entrySet().stream().filter(e -> e.getValue().size() == 2).count();
        log("2: %d".formatted(s));
        s = graph.entrySet().stream().filter(e -> e.getValue().size() == 1).count();
        log("1: %d".formatted(s));
    }

    public static void main(final String[] args) throws Exception {
        new Problem02(true).runSample(TEST1, 4);
        new Problem02(true).runSample(TEST2, 8);
        new Problem02(false).run();
    }

    private static final String TEST1 =
            """
            a -- b
            a -- c
            a -- d
            e -- a
            f -- e
            g -- f
            """;
    private static final String TEST2 =
            """
            a -- b
            a -- c
            a -- d
            e -- a
            e -- xx
            xx -- yy
            yy -- f
            f -- g
            f -- h1
            h1 -- h2
            h2 -- h3
            """;

    private record Edge(String v, long w) {}

    private static final class Compress {

        @SuppressWarnings({
            "PMD.AvoidLiteralsInIfCondition",
            "PMD.AvoidInstantiatingObjectsInLoops"
        })
        public static Map<String, Set<Edge>> compress(final Map<String, Set<Edge>> graphIn) {
            record State(String v, List<String> path) {}

            final Map<String, Set<Edge>> graphOut = new HashMap<>(graphIn);
            final Set<String> mm =
                    graphIn.keySet().stream()
                            .filter(k -> graphIn.get(k).size() > 2)
                            .collect(toSet());
            for (final String m : mm) {
                final Deque<State> q = new ArrayDeque<>(Set.of(new State(m, List.of(m))));
                final Set<String> seen = new HashSet<>(Set.of(m));
                while (!q.isEmpty()) {
                    final State curr = q.poll();
                    if ((mm.contains(curr.v) && !curr.v.equals(m))
                            || graphIn.get(curr.v).size() == 1) {
                        final List<String> path = curr.path();
                        if (path.size() == 2) {
                            continue;
                        }
                        graphOut.get(path.getFirst()).stream()
                                .filter(e -> e.v.equals(path.get(1)))
                                .findFirst()
                                .ifPresent(graphOut.get(path.getFirst())::remove);
                        graphOut.get(path.getLast()).stream()
                                .filter(e -> e.v.equals(path.get(path.size() - 2)))
                                .findFirst()
                                .ifPresent(graphOut.get(path.getLast())::remove);
                        graphOut.get(path.getFirst())
                                .add(new Edge(path.getLast(), path.size() - 1));
                        graphOut.get(path.getLast())
                                .add(new Edge(path.getFirst(), path.size() - 1));
                        IntStream.range(1, path.size() - 1)
                                .mapToObj(path::get)
                                .forEach(graphOut::remove);
                        continue;
                    }
                    for (final Edge nxt : graphIn.get(curr.v)) {
                        if (seen.contains(nxt.v)) {
                            continue;
                        }
                        seen.add(nxt.v);
                        final List<String> path = new ArrayList<>(curr.path);
                        path.add(nxt.v);
                        q.add(new State(nxt.v, path));
                    }
                }
            }
            return graphOut;
        }
    }

    private static final class MaxTreeDiameter {

        public static long maxTreeDiameter(final Map<String, Set<Edge>> graph) {
            final Set<String> visited = new HashSet<>();
            long max = 0;

            for (final String v : graph.keySet()) {
                if (!visited.contains(v)) {
                    final Edge best = bfsFarthest(graph, v, visited, true);
                    final Edge diam = bfsFarthest(graph, best.v, visited, false);
                    if (diam.w > max) {
                        max = diam.w;
                    }
                }
            }
            return max;
        }

        private static Edge bfsFarthest(
                final Map<String, Set<Edge>> graph,
                final String start,
                final Set<String> visited,
                final boolean markGlobal) {
            final Map<String, Long> dist = new HashMap<>();
            dist.put(start, 0L);
            final Deque<String> q = new ArrayDeque<>(List.of(start));
            String farthest = start;
            long max = 0;
            while (!q.isEmpty()) {
                final String curr = q.pop();
                if (markGlobal) {
                    visited.add(curr);
                }
                final long d = dist.get(curr);
                if (d > max) {
                    max = d;
                    farthest = curr;
                }
                for (final Edge e : graph.get(curr)) {
                    if (!dist.containsKey(e.v)) {
                        dist.put(e.v, d + e.w);
                        q.add(e.v);
                    }
                }
            }
            return new Edge(farthest, max);
        }
    }
}
