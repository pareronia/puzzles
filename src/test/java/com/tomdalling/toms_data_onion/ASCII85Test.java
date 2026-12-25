package com.tomdalling.toms_data_onion;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.Ignore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

final class ASCII85Test {

    private ASCII85Test() {}

    @Test
    void test() throws IOException {
        assertThat(ASCII85.decode("<~87cUR z D]o~>"))
                .isEqualTo(new byte[] {0x48, 0x65, 0x6C, 0x6C, 0x00, 0x00, 0x00, 0x00, 0x6F, 0x21});
    }

    @Test
    void emptyPayload() throws IOException {
        assertThat(ASCII85.decode("<~~>")).isEqualTo(new byte[0]);
    }

    @Test
    void tailPaddingLength2() throws IOException {
        // 2 chars -> 1 byte ('A' = 0x41 -> "5l")
        assertThat(ASCII85.decode("<~5l~>")).isEqualTo(new byte[] {0x41});
    }

    @Test
    void tailPaddingLength3() throws IOException {
        // 3 chars -> 2 bytes ("AB" = 0x41 0x42 -> "5sb")
        assertThat(ASCII85.decode("<~5sb~>")).isEqualTo(new byte[] {0x41, 0x42});
    }

    @Test
    void tailPaddingLength4() throws IOException {
        // 4 chars -> 3 bytes ("ABC" = 0x41 0x42 0x43 -> "5sdp")
        assertThat(ASCII85.decode("<~5sdp~>")).isEqualTo(new byte[] {0x41, 0x42, 0x43});
    }

    @Test
    void zeroBlocksBothAsShorthandAndExplicit() throws IOException {
        // Both 'z' and explicit '!!!!!' decode to four 0x00 bytes
        assertThat(ASCII85.decode("<~z!!!!!~>")).isEqualTo(new byte[8]);
    }

    @Test
    void decodesMaxUnsigned32BitValue() throws IOException {
        // 0xFFFFFFFF encodes to "s8W-!"
        final byte[] maxBytes = {(byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF};
        assertThat(ASCII85.decode("<~s8W-!~>")).isEqualTo(maxBytes);
    }

    @Test
    void arbitraryWhitespaceAcrossChunks() throws IOException {
        final String wrapped = "<~\n  9jqo^\r\n\tBlbD-  \n  BleB1  ~>";
        final byte[] expected = "Man is disti".getBytes(StandardCharsets.US_ASCII);
        assertThat(ASCII85.decode(wrapped)).isEqualTo(expected);
    }

    @Test
    void nullInput() {
        assertThatThrownBy(() -> ASCII85.decode(null)).isInstanceOf(NullPointerException.class);
    }

    @Ignore
    void test2() throws URISyntaxException, IOException {
        final Path path = Path.of("c:/temp", "output_2.txt");
        final String test = Files.readString(path, StandardCharsets.US_ASCII);
        final byte[] decoded = ASCII85.decode(test);
        assertThat(decoded.length % 8).isEqualTo(0);
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "<~8z7cUR~>", // 'z' inside a 5-char group
                "<~87cUz~>", // 'z' at end of an incomplete group
                "<~8~>", // single trailing char (invalid length 1)
                "<~87cUR D~>", // full group + single trailing char
                "<~s8W-\"~>", // 0x100000000 (overflows 32-bit unsigned max by 1)
                "<~uuuuu~>", // maximum base-85 digits (overflows 32-bit unsigned max)
                "<~87c v~>", // 'v' (ASCII 118, out of range > 'u')
                "<~87c\u007F~>", // DEL character (out of range)
                "9jqo^", // no delimiters
                "   \n\t  ",
                ""
            })
    void malformedInputs(final String invalidInput) {
        assertThatThrownBy(() -> ASCII85.decode(invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
