package com.tomdalling.toms_data_onion;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

final class Layer3Handler {

    private Layer3Handler() {}

    @SuppressWarnings("PMD.AvoidLiteralsInIfCondition")
    public static byte[] handle(final byte[] bytes) {
        //      System.out.println(bytes.length);
        //      if (bytesdecoded3.length % 8 != 0) {
        //          throw new IllegalArgumentException();
        //      }
        final List<Byte> ans = new ArrayList<>();
        final Deque<Character> q = new ArrayDeque<>();
        final StringBuilder bits7 = new StringBuilder();
        final StringBuilder bits8 = new StringBuilder();
        for (final byte b : bytes) {
            if (checkParity(b)) {
                final String s = Integer.toUnsignedString(b, 2);
                final String pad = "00000000000000000000000000000000".substring(s.length());
                bits7.append(pad).append(s);
                for (int j = 7; j >= 1; j--) {
                    q.addLast(bits7.charAt(bits7.length() - 1 - j));
                    if (q.size() == 8) {
                        q.forEach(bits8::append);
                        ans.add((byte) Integer.parseUnsignedInt(bits8.toString(), 2));
                        bits8.delete(0, bits8.length());
                        q.clear();
                    }
                }
                bits7.delete(0, bits7.length());
            }
        }
        return ans.stream().collect(new ByteArrayCollector(ans.size()));
    }

    static boolean checkParity(final byte b) {
        return parity(b) % 2 == (b & 0b00000001);
    }

    static int parity(final byte b) {
        int cnt = 0;
        int mask = 0b10000000;
        for (int j = 0; j < 7; j++) {
            if ((b & mask) == mask) {
                cnt++;
            }
            mask = mask >> 1;
        }
        return cnt;
    }

    private static class ByteArrayCollector implements Collector<Byte, byte[], byte[]> {

        private final int size;
        private int idx;

        public ByteArrayCollector(final int size) {
            this.size = size;
            this.idx = 0;
        }

        @Override
        public Supplier<byte[]> supplier() {
            return () -> new byte[this.size];
        }

        @Override
        public BiConsumer<byte[], Byte> accumulator() {
            return (arr, b) -> {
                arr[idx] = b;
                idx++;
            };
        }

        @Override
        public BinaryOperator<byte[]> combiner() {
            return null;
        }

        @Override
        public Function<byte[], byte[]> finisher() {
            return Function.identity();
        }

        @Override
        public Set<Characteristics> characteristics() {
            return Collections.emptySet();
        }
    }
}
