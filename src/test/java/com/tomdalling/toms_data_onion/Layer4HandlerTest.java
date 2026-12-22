package com.tomdalling.toms_data_onion;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.Random;

import org.junit.jupiter.api.Test;

final class Layer4HandlerTest {

    private Layer4HandlerTest() {
    }

    private final Random random = new Random(System.currentTimeMillis());

    @Test
    void getKey() throws IOException {
        final String input = "0123456789matchxxxxxxxxxxx";
        final byte[] key = new byte[5];
        for (int i = 0; i < key.length; i++) {
            key[i] = (byte) random.nextInt(256);
        }
        final byte[] encrypted = new byte[input.length()];
        for (int i = 0; i < input.length(); i++) {
            encrypted[i] = (byte) (input.charAt(i) ^ key[i % key.length]);
        }
        final byte[] ans = Layer4Handler.getKey(encrypted, "match", 10);
        assertThat(ans).isEqualTo(key);
    }
    
    @Test
    void find() throws IOException {
        final String input = "0123456789ABCDEF0123456789ABCDEF-------------xxxxxxxxxx";
        final byte[] key = new byte[32];
        for (int i = 0; i < key.length; i++) {
            key[i] = (byte) random.nextInt(256);
        }
        final byte[] encrypted = new byte[input.length()];
        for (int i = 0; i < input.length(); i++) {
            encrypted[i] = (byte) (input.charAt(i) ^ key[i % key.length]);
        }

        assertThat(Layer4Handler.find(encrypted, 32, "-----", key)).isTrue();
    }
}
