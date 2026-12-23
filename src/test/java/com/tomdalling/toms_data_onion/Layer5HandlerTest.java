package com.tomdalling.toms_data_onion;

import static org.assertj.core.api.Assertions.assertThat;

import com.tomdalling.toms_data_onion.Layer5Handler.IPv4Packet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HexFormat;

final class Layer5HandlerTest {

    private Layer5HandlerTest() {}

    private static final String TEST1 =
            """
            450000391a2b400040114e6dc0a8016408080808c350003500\
            258860123401000001000000000000076578616d706c650363\
            6f6d0000010001\
            """;

    private IPv4Packet packet;

    @BeforeEach
    void setUpPacket() {
        packet = IPv4Packet.fromBytes(HexFormat.of().parseHex(TEST1));
    }

    @Test
    void headerLength() {
        assertThat(packet.header().length()).isEqualTo(20);
    }

    @Test
    void totalLength() {
        assertThat(packet.header().totalLength()).isEqualTo(57);
    }

    @Test
    void sourceAddress() {
        assertThat(packet.header().sourceAddress()).isEqualTo(new int[] {192, 168, 1, 100});
    }

    @Test
    void destinationAddress() {
        assertThat(packet.header().destinationAddress()).isEqualTo(new int[] {8, 8, 8, 8});
    }

    @Test
    void sourcePort() {
        assertThat(packet.header().udpHeader().sourcePort()).isEqualTo(50_000);
    }

    @Test
    void destinationPort() {
        assertThat(packet.header().udpHeader().destinationPort()).isEqualTo(53);
    }

    @Test
    void udpLength() {
        assertThat(packet.header().udpHeader().length()).isEqualTo(37);
    }

    @Test
    void checksumsOk() {
        assertThat(packet.header().checksumsOk()).isTrue();
    }
}
