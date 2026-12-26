package com.tomdalling.toms_data_onion;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

import org.junit.jupiter.api.Test;

final class Layer7HandlerTest {

    private Layer7HandlerTest() {}

    private static final String HELLO = """
            5048C202A84D0000004F025009C40202E1014F02C1221D00000048300258034F\
            02B029000000483102500CC302AA574802C1213A000000483202487702486F02\
            487202486C0248640248210201656F33342C\
            """;

    @Test
    void test() {
        final byte[] out = Layer7Handler.handle(HexFormat.of().parseHex(HELLO));
        final String string = new String(out, StandardCharsets.US_ASCII);
        assertThat(string).isEqualTo("Hello, world!");
    }
}
