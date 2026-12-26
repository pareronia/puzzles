package io.github.autumncodewalk;

import static java.lang.Integer.parseInt;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

/**
 * <a href="https://autumncodewalk.github.io/problem/0/3/">Autumn Code Walk - Problem 3</a>
 */
public final class Problem03 extends ProblemBase {

    private Problem03(final boolean debug) {
        super(debug);
    }

    @Override
    public long solve(final List<String> input) {
        final byte[] bytes = Base64.getDecoder().decode(input.getFirst());
        final String string = new String(bytes, StandardCharsets.US_ASCII);
        final Parser parser = new Parser(string);
        final String[] lines = string.split("\n");
        return IntStream.range(0, parseInt(lines[1]))
                .mapToLong(
                        idx -> {
                            final Token object = parser.parseObject(parseInt(lines[idx + 2]));
                            return idx * Fingerprinter.calculate(object);
                        })
                .sum();
    }

    public static void main(final String[] args) throws Exception {
        new Problem03(true).runSample(TEST1, 732);
        new Problem03(true).runSample(setUpSample(TEST2), 26492);
        new Problem03(true).runSample(setUpSample(TEST3), 66);
        new Problem03(true).runSample(setUpSample(TEST4), 12);
        new Problem03(true).runSample(setUpSample(TEST5), 59);
        new Problem03(true).runSample(setUpSample(TEST6), 10005174361L);
        new Problem03(false).run();
    }

    private static String setUpSample(final String string) {
        return Base64.getEncoder()
                .encodeToString(
                        ("xxx\n2\n0000000016\n0000000029\n0\n" + string)
                                .getBytes(StandardCharsets.US_ASCII));
    }

    private static final String TEST1 =
            """
            xcdXCjQKMDAwMDAwMDA1MQowMDAwMDAwMDU0CjAwMDAwMDAxNDQKMDAwMDAwMDE4MQoKMAoKewogIC\
            AgImtpbmQiID0+ICJyb29cdCIKICAgICJzaXplIiA9PiAxMTEKICAgICJjb250ZW50IiA9PiBmYWxz\
            ZQogICAgImVuY29kaW5nIiA9PiBuaWwKfQoKW3RydWU7IGZhbHNlOyB0cnVlOyB0cnVlOyB0cnVlOy\
            AtMV0KCiJhY3ciCg==
            """;
    private static final String TEST2 =
            """
            {
              "format" => "acw"
              "size" => 6539
              "content" => false
              "inner" => {"value" => 12 }
            }
            """;
    private static final String TEST3 =
            """
            [11; -22; []; nil]
            """;
    private static final String TEST4 =
            """
            ["aaa\nbbb"; "\nxxx"]
            """;
    private static final String TEST5 =
            """
            { "lakaooygizhb" => true "kkpwktud" => true "" => nil "ohyyisumwcub" => {  }\
             "" => { "hjatziegussqzymklr" => ["ymha" ;  nil ;  +3877268592 ;  -0 ; \
              +249825421 ;  false ;  false ;  false] "zagzsflc" => false\
               "twlsprwyhcvattfci" => 1153354820  }  }
            """;
    private static final String TEST6 =
            """
            [-3331956606  ; { "ugfz" => false "oylalaseygj" => ["qzyzvinca";  true;  true;\
              606656134;  "&vp!\\i3x2:"] "qtu" => "izomi"  }  ; nil  ; false]
            """;

    private enum TokenType {
        STRING,
        INTEGER,
        BOOLEAN,
        NIL,
        MAP,
        ARRAY;
    }

    private record Token(TokenType type, Object value) {}

    private static final class Parser {
        private final String input;
        private int pos;

        public Parser(final String string) {
            this.input = string;
            this.pos = 0;
        }

        public Token parseObject(final int pos) {
            this.pos = pos;
            return this.parseObject();
        }

        private Token parseObject() {
            final char c = this.peek();
            return switch (c) {
                case '"' -> this.parseString();
                case '{' -> this.parseMap();
                case '[' -> this.parseArray();
                case 't' -> this.parseBoolean(true);
                case 'f' -> this.parseBoolean(false);
                case 'n' -> this.parseNil();
                case '+', '-' -> this.parseInteger();
                default -> {
                    if (Character.isDigit(c)) {
                        yield this.parseInteger();
                    }
                    throw new IllegalStateException(
                            "Unexpected character: " + c + " at pos " + this.pos);
                }
            };
        }

        private void skipWhitespace() {
            while (this.pos < input.length()) {
                final char c = input.charAt(this.pos);
                if (c == ' ' || c == '\n') {
                    this.pos++;
                } else {
                    break;
                }
            }
        }

        private char peek() {
            this.skipWhitespace();
            return this.pos < input.length() ? input.charAt(this.pos) : '\0';
        }

        private void advance(final int n) {
            for (int i = 0; i < n; i++) {
                this.skipWhitespace();
                this.pos++;
            }
        }

        private Token parseString() {
            this.skipWhitespace();
            if (this.pos < input.length() && input.charAt(this.pos) == '"') {
                this.pos++;
            }
            final StringBuilder sb = new StringBuilder();
            while (this.pos < input.length()) {
                final char c = input.charAt(this.pos++);
                if (c == '"') {
                    return new Token(TokenType.STRING, sb.toString());
                }
                if (c == '\\' && this.pos < input.length()) {
                    sb.append(input.charAt(this.pos++));
                } else {
                    sb.append(c);
                }
            }
            throw new IllegalStateException("Unterminated string");
        }

        private Token parseBoolean(final boolean bool) {
            this.advance(4);
            if (bool) {
                return new Token(TokenType.BOOLEAN, Boolean.TRUE);
            } else {
                this.advance(1);
                return new Token(TokenType.BOOLEAN, Boolean.FALSE);
            }
        }

        private Token parseNil() {
            this.advance(3);
            return new Token(TokenType.NIL, null);
        }

        private Token parseInteger() {
            final int start = this.pos;
            if (input.charAt(this.pos) == '+' || input.charAt(this.pos) == '-') {
                this.pos++;
            }
            while (this.pos < input.length() && Character.isDigit(input.charAt(this.pos))) {
                this.pos++;
            }
            return new Token(TokenType.INTEGER, Long.parseLong(input.substring(start, this.pos)));
        }

        private Token parseMap() {
            this.skipWhitespace();
            if (this.pos < input.length() && input.charAt(this.pos) == '{') {
                this.pos++;
            }
            final Map<Token, Token> map = new HashMap<>();
            while (true) {
                this.skipWhitespace();
                if (this.pos >= input.length() || input.charAt(this.pos) == '}') {
                    break;
                }
                final Token key = this.parseObject();
                this.skipWhitespace();
                if (this.pos + 1 >= input.length()
                        || input.charAt(this.pos) != '='
                        || input.charAt(this.pos + 1) != '>') {
                    throw new IllegalStateException("Expected '=>' at pos " + this.pos);
                }
                this.pos += 2;
                final Token value = this.parseObject();
                map.put(key, value);
            }
            if (this.pos < input.length() && input.charAt(this.pos) == '}') {
                this.pos++;
            }
            return new Token(TokenType.MAP, map);
        }

        private Token parseArray() {
            this.skipWhitespace();
            if (this.pos < input.length() && input.charAt(this.pos) == '[') {
                this.pos++;
            }
            final List<Token> array = new ArrayList<>();
            while (true) {
                this.skipWhitespace();
                if (this.pos >= input.length() || input.charAt(this.pos) == ']') {
                    break;
                }
                array.add(this.parseObject());
                this.skipWhitespace();
                if (this.pos < input.length() && input.charAt(this.pos) == ';') {
                    this.pos++;
                }
            }
            if (this.pos < input.length() && input.charAt(this.pos) == ']') {
                this.pos++;
            }
            return new Token(TokenType.ARRAY, array);
        }
    }

    private static final class Fingerprinter {

        @SuppressWarnings("unchecked")
        public static long calculate(final Token token) {
            return switch (token) {
                case Token(final var type, final String string) when type == TokenType.STRING ->
                        string.length();
                case Token(final var type, final Long integer) when type == TokenType.INTEGER ->
                        Math.abs(integer);
                case Token(final var type, final Boolean bool) when type == TokenType.BOOLEAN ->
                        bool.booleanValue() ? 1 : 0;
                case Token(final var type, final var value) -> {
                    if (type == TokenType.NIL) {
                        yield 31;
                    } else if (type == TokenType.MAP) {
                        final Map<Token, Token> map = (Map<Token, Token>) value;
                        yield map.entrySet().stream()
                                        .mapToLong(
                                                e ->
                                                        calculate(e.getKey())
                                                                * calculate(e.getValue()))
                                        .sum()
                                + 3;
                    } else if (type == TokenType.ARRAY) {
                        yield ((List<Token>) value)
                                        .stream().mapToLong(Fingerprinter::calculate).sum()
                                + 1;
                    } else {
                        throw new IllegalStateException("Unexpected token type");
                    }
                }
            };
        }
    }
}
