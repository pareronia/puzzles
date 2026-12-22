package com.tomdalling.toms_data_onion;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

final class Layer3HandlerTest {

    private Layer3HandlerTest() {}

    @ParameterizedTest
    @CsvSource({"85, 3", "1, 0", "255, 7"})
    void parity(final int input, final int expected) {
        assertThat(Layer3Handler.parity((byte) input)).isEqualTo(expected);
    }

    @ParameterizedTest
    @ValueSource(ints = {0b01010101, 0b00000000, 0b11111111})
    void checkParity(final int input) {
        assertThat(Layer3Handler.checkParity((byte) input)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {0b00000001, 0b10010001, 0b11111110})
    void checkParityFalse(final int input) {
        assertThat(Layer3Handler.checkParity((byte) input)).isFalse();
    }

    @Test
    void handle() {
        final byte[] input = {
            (byte) 0b10000001, // parity ok
            (byte) 0b10000001, // parity ok
            (byte) 0b10000001, // parity ok
            (byte) 0b10000001, // parity ok
            (byte) 0b10000001, // parity ok
            (byte) 0b10000001, // parity ok
            (byte) 0b10000001, // parity ok
            (byte) 0b00000001, // parity nok
            (byte) 0b00000011 // parity ok
        };
        final byte[] expected = {
            (byte) 0b10000001,
            (byte) 0b00000010,
            (byte) 0b00000100,
            (byte) 0b00001000,
            (byte) 0b00010000,
            (byte) 0b00100000,
            (byte) 0b00000001
        };
        assertThat(Layer3Handler.handle(input)).isEqualTo(expected);
    }
}
