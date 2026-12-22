package com.tomdalling.toms_data_onion;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.stream.IntStream;

final class ASCII85 {

    private static final long UNSIGNED_INT_MAX = 0xffffffffL;
    private static final byte[] FOUR_ZEROES = {0x00, 0x00, 0x00, 0x00};
    private static final int CHUNK_SIZE = 5;

    private ASCII85() {}

    @SuppressWarnings("PMD.AvoidLiteralsInIfCondition")
    public static byte[] decode(final String input) throws IOException {
        Objects.requireNonNull(input, "Expected string input");
        final String string = trim(input);
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int cnt = 0;
        final char[] chunk = new char[CHUNK_SIZE];
        for (int i = 0; i < string.length(); i++) {
            final char ch = string.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (ch == 'z') {
                if (cnt != 0) {
                    throw new IllegalArgumentException();
                }
                baos.write(FOUR_ZEROES);
                continue;
            }
            if (ch < '!' || ch > 'u') {
                throw new IllegalArgumentException();
            }
            chunk[cnt] = ch;
            cnt++;
            if (cnt == CHUNK_SIZE) {
                writeChunk(baos, chunk, 4);
                cnt = 0;
            }
        }
        if (cnt > 0) {
            if (cnt == 1) {
                throw new IllegalArgumentException();
            }
            IntStream.range(cnt, CHUNK_SIZE).forEach(i -> chunk[i] = 'u');
            writeChunk(baos, chunk, cnt - 1);
        }
        return baos.toByteArray();
    }

    private static void writeChunk(
            final ByteArrayOutputStream baos, final char[] chunk, final int n) throws IOException {
        final long value =
                IntStream.iterate(4, j -> j >= 0, j -> j - 1)
                        .mapToLong(j -> (chunk[4 - j] - '!') * (long) Math.pow(85, j))
                        .sum();
        if (value > UNSIGNED_INT_MAX) {
            throw new IllegalArgumentException();
        }
        int nn = n;
        for (int j = 24; nn > 0; j -= 8, nn--) {
            baos.write((int) ((value >>> j) & 0xff));
        }
    }

    private static String trim(final String input) {
        String string = input.trim();
        if (string.isEmpty()) {
            throw new IllegalArgumentException();
        }
        final int start = string.indexOf("<~");
        if (start == -1) {
            throw new IllegalArgumentException();
        } else {
            string = string.substring(start + 2);
        }
        final int end = string.lastIndexOf("~>");
        if (start == -1) {
            throw new IllegalArgumentException();
        } else {
            string = string.substring(0, end);
        }
        return string;
    }
}
