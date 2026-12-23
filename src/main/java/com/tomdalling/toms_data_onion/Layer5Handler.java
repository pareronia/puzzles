package com.tomdalling.toms_data_onion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

final class Layer5Handler {

    private static final int DESTINATION_PORT = 42_069;
    private static final int[] DESTINATION_ADDRESS = {10, 1, 1, 200};
    private static final int[] SOURCE_ADDRESS = {10, 1, 1, 10};

    private Layer5Handler() {}

    public static byte[] handle(final byte[] bytes) {
        final List<byte[]> payloads = new ArrayList<>();
        int offset = 0;
        while (offset < bytes.length) {
            final byte[] chunk = Arrays.copyOfRange(bytes, offset, bytes.length);
            final IPv4Packet packet = IPv4Packet.fromBytes(chunk);
            if (Arrays.equals(packet.header().sourceAddress(), SOURCE_ADDRESS)
                    && Arrays.equals(packet.header().destinationAddress(), DESTINATION_ADDRESS)
                    && packet.header().udpHeader().destinationPort() == DESTINATION_PORT
                    && packet.header().checksumsOk()) {
                payloads.add(
                        Arrays.copyOfRange(
                                bytes,
                                offset + packet.header().length + 8,
                                offset + packet.header().totalLength()));
            }
            offset += packet.header().totalLength();
        }
        final int totalLength = payloads.stream().mapToInt(a -> a.length).sum();
        final byte[] ans = new byte[totalLength];
        int size = 0;
        for (final byte[] payload : payloads) {
            System.arraycopy(payload, 0, ans, size, payload.length);
            size += payload.length;
        }
        return ans;
    }

    record IPv4Header(
            int length,
            int totalLength,
            int[] sourceAddress,
            int[] destinationAddress,
            UDPHeader udpHeader,
            boolean checksumsOk) {

        private static final int IP_VERSION_4 = 0x40;
        private static final int OFFSET_IPV4_CHECKSUM = 10;
        private static final int OFFSET_UDP_CHECKSUM = 6;
        private static final int PROTOCOL_UDP = 17;

        public static IPv4Header fromBytes(final byte[] bytes) {
            if ((bytes[0] & 0xF0) != IP_VERSION_4) {
                throw new IllegalArgumentException();
            }
            if (bytes[9] != PROTOCOL_UDP) {
                throw new IllegalArgumentException();
            }
            final int checksum = (unsigned(bytes[10]) << 8) | unsigned(bytes[11]);
            final int ihl = bytes[0] & 0b00001111;
            final int length = ihl * 32 / 8;
            final int calculated = calculateHeaderChecksum(bytes, length);
            final int[] sourceAddress = new int[4];
            final int[] destinationAddress = new int[4];
            IntStream.range(0, 4)
                    .forEach(
                            i -> {
                                sourceAddress[i] = unsigned(bytes[12 + i]);
                                destinationAddress[i] = unsigned(bytes[16 + i]);
                            });
            final int totalLength = bytes[2] << 8 | bytes[3];
            final UDPHeader udpHeader =
                    UDPHeader.fromBytes(Arrays.copyOfRange(bytes, length, totalLength));
            final int calculatedUDP = calculateUDPHeaderChecksum(bytes, length, udpHeader.length);
            return new IPv4Header(
                    length,
                    totalLength,
                    sourceAddress,
                    destinationAddress,
                    udpHeader,
                    checksum == calculated && udpHeader.checksum == calculatedUDP);
        }

        private static int calculateHeaderChecksum(final byte[] bytes, final int length) {
            final List<Integer> words = new ArrayList<>();
            for (int i = 0; i < length; i += 2) {
                if (i == OFFSET_IPV4_CHECKSUM) {
                    continue;
                }
                int word = unsigned(bytes[i]) << 8;
                if (i + 1 < length) {
                    word |= unsigned(bytes[i + 1]);
                }
                words.add(word);
            }
            return InternetChecksum.calculate(words);
        }

        private static int calculateUDPHeaderChecksum(
                final byte[] bytes, final int offset, final int length) {
            final List<Integer> words = new ArrayList<>();
            IntStream.iterate(12, i -> i < 20, i -> i + 2)
                    .forEach(i -> words.add((unsigned(bytes[i]) << 8) | unsigned(bytes[i + 1])));
            words.add(unsigned(bytes[9]));
            words.add((unsigned(bytes[offset + 4]) << 8) | unsigned(bytes[offset + 5]));
            for (int i = offset; i < offset + length; i += 2) {
                if (i - offset == OFFSET_UDP_CHECKSUM) {
                    continue;
                }
                int word = unsigned(bytes[i]) << 8;
                if (i + 1 < offset + length) {
                    word |= unsigned(bytes[i + 1]);
                }
                words.add(word);
            }
            return InternetChecksum.calculate(words);
        }
    }

    record UDPHeader(int sourcePort, int destinationPort, int length, int checksum) {

        public static UDPHeader fromBytes(final byte[] bytes) {
            final int sourcePort = unsigned(bytes[0]) << 8 | unsigned(bytes[1]);
            final int destinationPort = unsigned(bytes[2]) << 8 | unsigned(bytes[3]);
            final int length = unsigned(bytes[4]) << 8 | unsigned(bytes[5]);
            final int checksum = unsigned(bytes[6]) << 8 | unsigned(bytes[7]);
            return new UDPHeader(sourcePort, destinationPort, length, checksum);
        }
    }

    record IPv4Packet(IPv4Header header) {

        public static IPv4Packet fromBytes(final byte[] bytes) {
            final IPv4Header header = IPv4Header.fromBytes(bytes);
            return new IPv4Packet(header);
        }
    }

    private static final class InternetChecksum {

        private static int calculate(final List<Integer> words) {
            long calculated = 0;
            for (final int word : words) {
                calculated += word;
                if ((calculated & 0xFFFF0000L) != 0) {
                    calculated = (calculated & 0xFFFFL) + (calculated >>> 16);
                }
            }
            while ((calculated >>> 16) != 0) {
                calculated = (calculated & 0xFFFFL) + (calculated >>> 16);
            }
            return (int) (~calculated & 0xFFFF);
        }
    }

    private static int unsigned(final byte b) {
        return Byte.toUnsignedInt(b);
    }
}
