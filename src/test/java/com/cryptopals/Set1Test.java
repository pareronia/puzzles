package com.cryptopals;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Base64;
import java.util.Map;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

class Set1Test {

    @Test
    void challenge1() {
        final String hex =
                """
                49276d206b696c6c696e6720796f757220627261696e206c\
                696b65206120706f69736f6e6f7573206d757368726f6f6d\
                """;
        final byte[] ans = Base64.getEncoder().encode(b16(hex));
        assertThat(ans)
                .isEqualTo(b("SSdtIGtpbGxpbmcgeW91ciBicmFpbiBsaWtlIGEgcG9pc29ub3VzIG11c2hyb29t"));
    }

    @Test
    void challenge2() {
        final String lhs = "1c0111001f010100061a024b53535009181c";
        final String rhs = "686974207468652062756c6c277320657965";

        final byte[] ans = Xor.fixed(b16(lhs), b16(rhs));

        assertThat(ans).isEqualTo(b16("746865206b696420646f6e277420706c6179"));
    }

    @Test
    void challenge3() {
        final String lhs = "1b37373331363f78151b7f2b783431333d78397828372d363c78373e783a393b3736";

        final byte[] ans = combinations(b16(lhs)).max(comparing(Score::score)).get();

        assertThat(ans).isEqualTo(b("Cooking MC's like a pound of bacon"));
    }

    @Test
    void challenge4() throws IOException {
        final byte[] ans =
                Files.lines(resource("com.cryptopals_4.txt"))
                        .flatMap(s -> combinations(b16(s)))
                        .max(comparing(Score::score))
                        .get();

        assertThat(ans).isEqualTo(b("Now that the party is jumping\n"));
    }

    @Test
    void challenge5() {
        final String s =
                "Burning 'em, if you ain't quick and nimble\nI go crazy when I hear a cymbal";
        final String key = "ICE";

        final byte[] ans = Xor.repeating(b(s), b(key));

        final byte[] expected =
                b16(
                        """
                        0b3637272a2b2e63622c2e69692a23693a2a3c6324202d623d63343c2a26226324272765272\
                        a282b2f20430a652e2c652a3124333a653e2b2027630c692b20283165286326302e27282f\
                        """);
        assertThat(ans).isEqualTo(expected);
    }

    @Test
    void challenge6() throws IOException {
        assertThat(HammingDistance.between(b("this is a test"), b("wokka wokka!!!"))).isEqualTo(37);

        final byte[] encoded = b64(resource("com.cryptopals_6.txt"));
        final Path pathExpected = resource("com.cryptopals_6_solution.txt");

        final byte[] ans = Viginère.decode(encoded);

        assertThat(ans).isEqualTo(Files.readAllBytes(pathExpected));
    }

    @Test
    void challenge7() throws IOException, GeneralSecurityException {
        final byte[] encoded = b64(resource("com.cryptopals_7.txt"));
        final Path pathExpected = resource("com.cryptopals_6_solution.txt");

        final byte[] ans = AES_ECB.decode(encoded, b("YELLOW SUBMARINE"));

        assertThat(ans).isEqualTo(Files.readAllBytes(pathExpected));
    }

    @Test
    void challenge8() throws IOException {
        final byte[] ans =
                Files.lines(resource("com.cryptopals_8.txt"))
                        .map(this::b64)
                        .filter(this::hasRepeated16ByteSegments)
                        .findFirst()
                        .orElseThrow();

        final byte[] expected =
                b64(
                        """
                        d880619740a8a19b7840a8a31c810a3d08649af70dc06f4fd5d2d69c744cd283\
                        e2dd052f6b641dbf9d11b0348542bb5708649af70dc06f4fd5d2d69c744cd283\
                        9475c9dfdbc1d46597949d9c7e82bf5a08649af70dc06f4fd5d2d69c744cd283\
                        97a93eab8d6aecd566489154789a6b0308649af70dc06f4fd5d2d69c744cd283\
                        d403180c98c8f6db1f2a3f9c4040deb0ab51b29933f2c123c58386b06fba186a\
                        """);
        assertThat(ans).isEqualTo(expected);
    }

    private boolean hasRepeated16ByteSegments(final byte[] bytes) {
        final Map<Integer, Long> hist =
                IntStream.iterate(0, i -> i < bytes.length, i -> i + 16)
                        .boxed()
                        .map(i -> Arrays.hashCode(Arrays.copyOfRange(bytes, i, i + 16)))
                        .collect(groupingBy(k -> k, counting()));
        return hist.values().stream().anyMatch(v -> v > 1);
    }

    private Stream<byte[]> combinations(final byte[] lhs) {
        return IntStream.rangeClosed(0, 255).mapToObj(i -> Xor.singleByte(lhs, (byte) i));
    }

    private byte[] b(final String string) {
        return string.getBytes(StandardCharsets.US_ASCII);
    }

    private byte[] b16(final String hex) {
        return Hex.getBytes(hex);
    }

    private byte[] b64(final String s) {
        return Base64.getDecoder().decode(s);
    }

    private byte[] b64(final Path path) throws IOException {
        return Base64.getMimeDecoder().decode(Files.readAllBytes(path));
    }

    private Path resource(final String filename) {
        try {
            return Path.of(this.getClass().getResource(filename).toURI());
        } catch (final URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
