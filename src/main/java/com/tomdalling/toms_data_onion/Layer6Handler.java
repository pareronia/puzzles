package com.tomdalling.toms_data_onion;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class Layer6Handler {

    private Layer6Handler() {}

    public static byte[] handle(final byte[] bytes) {
        try {
            final byte[] kek = Arrays.copyOfRange(bytes, 0, 32);
            final byte[] ivUnwrap = Arrays.copyOfRange(bytes, 32, 40);
            final byte[] encryptedKey = Arrays.copyOfRange(bytes, 40, 80);
            final byte[] ivDecrypt = Arrays.copyOfRange(bytes, 80, 96);
            final byte[] payload = Arrays.copyOfRange(bytes, 96, bytes.length);
            final Key key = getEncryptionKey(kek, ivUnwrap, encryptedKey);
            return decryptPayload(key, ivDecrypt, payload);
        } catch (InvalidKeyException
                | NoSuchAlgorithmException
                | NoSuchPaddingException
                | InvalidAlgorithmParameterException
                | IllegalBlockSizeException
                | BadPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    private static Key getEncryptionKey(
            final byte[] kek, final byte[] ivUnwrap, final byte[] encryptedKey)
            throws NoSuchAlgorithmException,
                    NoSuchPaddingException,
                    InvalidKeyException,
                    InvalidAlgorithmParameterException {
        final Cipher cipher = Cipher.getInstance("AESWrap");
        cipher.init(
                Cipher.UNWRAP_MODE, new SecretKeySpec(kek, "AES"), new IvParameterSpec(ivUnwrap));
        return cipher.unwrap(encryptedKey, "AES", Cipher.SECRET_KEY);
    }

    private static byte[] decryptPayload(
            final Key key, final byte[] ivDecrypt, final byte[] payload)
            throws NoSuchAlgorithmException,
                    NoSuchPaddingException,
                    InvalidKeyException,
                    InvalidAlgorithmParameterException,
                    IllegalBlockSizeException,
                    BadPaddingException {
        final Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(ivDecrypt));
        return cipher.doFinal(payload);
    }
}
