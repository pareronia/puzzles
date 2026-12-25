package com.tomdalling.toms_data_onion;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class DataOnion {

    private DataOnion() {}

    private void run() {
        String string = getInput();
        print(string);
        for (int layer = 1; layer <= 7; layer++) {
            string = handle(string, layer);
        }
    }

    private String getInput() {
        try {
            final Path path = Path.of(this.getClass().getResource("input_0.txt").toURI());
            return Files.readString(path, StandardCharsets.US_ASCII);
        } catch (URISyntaxException | IOException e) {
            throw new DataOnionException(e);
        }
    }

    @SuppressWarnings("PMD.AvoidLiteralsInIfCondition")
    private String handle(final String stringIn, final int layer) {
        final byte[] decoded = ASCII85.decode(stringIn);
        final byte[] bytes;
        if (layer == 1) {
            bytes = decoded;
        } else {
            bytes = call(getHandler(layer), "handle", decoded);
        }
        output(bytes, "output_%d.txt".formatted(layer));
        final String stringOut = new String(bytes, StandardCharsets.US_ASCII);
        print(stringOut);
        return stringOut;
    }

    private Class<?> getHandler(final int layer) {
        final String name = this.getClass().getCanonicalName();
        final String thePackage = name.substring(0, name.lastIndexOf('.'));
        final String className = "%s.Layer%dHandler".formatted(thePackage, layer);
        try {
            return Class.forName(className);
        } catch (final ClassNotFoundException e) {
            throw new DataOnionException(e);
        }
    }

    private byte[] call(final Class<?> handler, final String method, final Object... args) {
        try {
            final Method m = handler.getDeclaredMethod(method, args[0].getClass());
            return (byte[]) m.invoke(handler, args[0]);
        } catch (NoSuchMethodException
                | SecurityException
                | IllegalAccessException
                | InvocationTargetException e) {
            throw new DataOnionException(e);
        }
    }

    private void output(final byte[] bytes, final String filename) {
        try {
            final Path dirs = Path.of(".", "output", this.getClass().getCanonicalName());
            Files.createDirectories(dirs);
            Files.write(dirs.resolve(filename), bytes);
        } catch (final IOException e) {
            throw new DataOnionException(e);
        }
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
        new DataOnion().run();
    }
}
