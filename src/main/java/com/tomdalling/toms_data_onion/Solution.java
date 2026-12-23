package com.tomdalling.toms_data_onion;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Solution {

    private Solution() {
    }

    private void run() throws URISyntaxException, IOException {
        final Path path = Path.of(this.getClass().getResource("input_0.txt").toURI());
        final String layer0 = Files.readString(path, StandardCharsets.US_ASCII);
        print(layer0);
        final byte[] decoded1 = ASCII85.decode(layer0);
        output(decoded1, "output_1.txt");
        final String layer1 = new String(decoded1, StandardCharsets.US_ASCII);
        print(layer1);
        final byte[] decoded2 = Layer2Handler.handle(ASCII85.decode(layer1));
        output(decoded2, "output_2.txt");
        final String layer2 = new String(decoded2, StandardCharsets.US_ASCII);
        print(layer2);
        final byte[] decoded3 = Layer3Handler.handle(ASCII85.decode(layer2));
        output(decoded3, "output_3.txt");
        final String layer3 = new String(decoded3, StandardCharsets.US_ASCII);
        print(layer3);
        final byte[] decoded4 = Layer4Handler.handle(ASCII85.decode(layer3));
        output(decoded4, "output_4.txt");
        final String layer4 = new String(decoded4, StandardCharsets.US_ASCII);
        print(layer4);
        final byte[] decoded5 = Layer5Handler.handle(ASCII85.decode(layer4));
        output(decoded5, "output_5.txt");
        final String layer5 = new String(decoded5, StandardCharsets.US_ASCII);
        print(layer5);
        final byte[] decoded6 = Layer6Handler.handle(ASCII85.decode(layer5));
        output(decoded6, "output_6.txt");
        final String layer6 = new String(decoded6, StandardCharsets.US_ASCII);
        print(layer6);
    }

    private void output(final byte[] bytes, final String filename)
            throws IOException, URISyntaxException {
        final Path dirs = Path.of(".", "output", this.getClass().getCanonicalName());
        Files.createDirectories(dirs);
        Files.write(dirs.resolve(filename), bytes);
    }

    @SuppressWarnings("PMD.SystemPrintln")
    private void print(final String lines) {
        for (final String line : lines.split("\\r?\\n")) {
            if (line.startsWith("<~")) {
                break;
            }
            System.out.println(line);
        }
    }

    public static void main(final String[] args) throws Exception {
        new Solution().run();
    }
}
