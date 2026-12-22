package com.tomdalling.toms_data_onion;

final class Layer2Handler {

    private Layer2Handler() {}

    public static byte[] handle(final byte[] bytes) {
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] ^= 0b01010101;
            final int unsignedByte = bytes[i] & 0xFF;
            final int carry = (unsignedByte & 0b00000001) << 7;
            bytes[i] = (byte) ((unsignedByte >>> 1) | carry);
        }
        return bytes;
    }
}
