package org.docker;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class Task4 {
    private final int bitLength = 512;
    private final int blockSize = 50;
    String message = "Cryptography is fun and educational! Learning RSA encryption and decryption with Python helps understand public key cryptosystems.";
    SecureRandom random = new SecureRandom();

    BigInteger p = BigInteger.probablePrime(bitLength, random);
    BigInteger q = BigInteger.probablePrime(bitLength, random);

    private BigInteger calculate_n(){
       return p.multiply(q);
    }

    private BigInteger calculate_phi(){
        return (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
    }

    private BigInteger find_e(){
        BigInteger e =BigInteger.valueOf(65537);
        while(!calculate_phi().gcd(e).equals(BigInteger.ONE)){
            e = e.add(BigInteger.TWO);
        }
        return e;
    }

    private BigInteger calculate_d(){
        return find_e().modInverse(calculate_phi());
    }

    public String encrypt(String message) {
        byte[] messageBytes = message.getBytes(StandardCharsets.UTF_8);
        List<String> cipherBlocks = new ArrayList<>();

        for (int i = 0; i < messageBytes.length; i += blockSize) {
            int len = Math.min(blockSize, messageBytes.length - i);
            byte[] block = new byte[len];
            System.arraycopy(messageBytes, i, block, 0, len);

            BigInteger m = new BigInteger(1, block);
            BigInteger c = m.modPow(find_e(), calculate_n());
            cipherBlocks.add(Base64.getEncoder().encodeToString(c.toByteArray()));
        }

        return String.join(":", cipherBlocks);
    }

    public String decrypt(String cipherText) {
        String[] cipherBlocks = cipherText.split(":");
        List<byte[]> messageBytesList = new ArrayList<>();

        for (String block : cipherBlocks) {
            byte[] cipherBytes = Base64.getDecoder().decode(block);
            BigInteger c = new BigInteger(1, cipherBytes);
            BigInteger m = c.modPow(calculate_d(), calculate_n());
            byte[] bytes = m.toByteArray();

            if (bytes[0] == 0) {
                byte[] tmp = new byte[bytes.length - 1];
                System.arraycopy(bytes, 1, tmp, 0, tmp.length);
                bytes = tmp;
            }
            messageBytesList.add(bytes);
        }

        int totalLength = messageBytesList.stream().mapToInt(b -> b.length).sum();
        byte[] allBytes = new byte[totalLength];
        int pos = 0;
        for (byte[] b : messageBytesList) {
            System.arraycopy(b, 0, allBytes, pos, b.length);
            pos += b.length;
        }

        return new String(allBytes, StandardCharsets.UTF_8);
    }

    public void done_task4(){
        String cipher = encrypt(message);
        String decrypted = decrypt(cipher);

        System.out.println("Відкритий текст : " + message);
        System.out.println("Зашифрований текст (Base64): " + cipher);
        System.out.println("Розшифрований текст : " + decrypted);
    }
}
