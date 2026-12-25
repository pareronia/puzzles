package com.tomdalling.toms_data_onion;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;

final class Layer2HandlerTest {

    private Layer2HandlerTest() {}

    private static final class BytesProvider implements ArgumentsProvider {

        @Override
        public Stream<? extends Arguments> provideArguments(final ExtensionContext context)
                throws Exception {
            return Stream.of(
                    Arguments.of(new byte[] {(byte) 0b10110100}, new byte[] {(byte) 0b11110000}),
                    Arguments.of(new byte[] {(byte) 0b00000000}, new byte[] {(byte) 0b10101010}),
                    Arguments.of(new byte[] {(byte) 0b11111111}, new byte[] {(byte) 0b01010101}),
                    Arguments.of(
                            new byte[] {(byte) 0b1111111100000000},
                            new byte[] {(byte) 0b0101010110101010}));
        }
    }

    @ParameterizedTest
    @ArgumentsSource(BytesProvider.class)
    void test(final byte[] input, final byte[] expected) {
        assertThat(Layer2Handler.handle(input)).isEqualTo(expected);
    }
}
