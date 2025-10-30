package org.docker;

public class Task2 {
    static final String ALPHABET = "абвгґдеєжзииіїйклмнопрстуфхцчшщьюя";

    static char encryptChar(char p, char k) {
        int n = ALPHABET.length();
        int i = ALPHABET.indexOf(p);
        int j = ALPHABET.indexOf(k);
        if (i == -1) return p;
        return ALPHABET.charAt((i + j) % n);
    }

    static char decryptChar(char c, char k) {
        int n = ALPHABET.length();
        int i = ALPHABET.indexOf(c);
        int j = ALPHABET.indexOf(k);
        if (i == -1) return c;
        return ALPHABET.charAt((i - j + n) % n);
    }

    static String encrypt(String text, String key) {
        text = text.toLowerCase();
        key = key.toLowerCase();
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char k = key.charAt(i % key.length());
            res.append(encryptChar(text.charAt(i), k));
        }
        return res.toString();
    }

    static String decrypt(String cipher, String key) {
        cipher = cipher.toLowerCase();
        key = key.toLowerCase();
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < cipher.length(); i++) {
            char k = key.charAt(i % key.length());
            res.append(decryptChar(cipher.charAt(i), k));
        }
        return res.toString();
    }

    public void done_task2(){
        String plain = "криптографічніметодизахистуінформації";
        String key = "палюга";

        String cipher = encrypt(plain, key);
        String decrypted = decrypt(cipher, key);

        System.out.println("Відкритий текст : " + plain);
        System.out.println("Ключ           : " + key);
        System.out.println("Шифротекст     : " + cipher);
        System.out.println("Розшифровано   : " + decrypted);
    }
}
