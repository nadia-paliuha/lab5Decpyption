package org.docker;

import java.math.BigInteger;
import java.util.Random;

public class Task3 {
    Random rnd = new Random();
    BigInteger p = BigInteger.probablePrime(16, rnd);
    BigInteger q = BigInteger.probablePrime(16, rnd);
    BigInteger M = BigInteger.valueOf(100);

    private BigInteger calculate_n(){
        return p.multiply(q);
    }

    private BigInteger calculate_phi(){
        return (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
    }

    private BigInteger find_e(BigInteger phi){
        BigInteger e = BigInteger.valueOf(65537); // стандартне значення
        while (!phi.gcd(e).equals(BigInteger.ONE)) {
            e = e.add(BigInteger.TWO);
        }
        return e;
    }

    private BigInteger find_d(BigInteger e, BigInteger phi){
        return e.modInverse(phi);
    }

    private BigInteger encrypt_M(){
        return M.modPow(find_e(calculate_phi()), calculate_n());
    }

    private BigInteger decrypt_M(){
        BigInteger phi = calculate_phi();
        BigInteger e = find_e(phi);
        return encrypt_M().modPow(find_d(e, phi), calculate_n());
    }


    public void done_task3(){
        BigInteger phi = calculate_phi();
        BigInteger e = find_e(phi);
        BigInteger n = calculate_n();
        BigInteger d = find_d(e, phi);

        System.out.println("p = " + p);
        System.out.println("q = " + q);
        System.out.println("n = " + n);
        System.out.println("phi = " + phi);
        System.out.println("Відкритий ключ (e,n): (" + e + "," + n + ")");
        System.out.println("Закритий ключ (d,n): (" + d + "," + n + ")");

        System.out.println("Зашифрований текст C = " + encrypt_M());
        System.out.println("Розшифрований текст M = " + decrypt_M());
    }




    // 6. Шифрування


    // 7. Розшифрування

}
