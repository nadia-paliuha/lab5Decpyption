package org.docker;

public class Task1 {
    String cipher = "vppanlwxlyopyncjae";

    public void done_task1() {
        for(int k = 0; k< 26;k++)
        {
            StringBuilder plain = new StringBuilder();
            for (char c : cipher.toCharArray()) {
                if (c >= 'a' && c <= 'z') {
                    char dec = (char) ((c - 'a' - k + 26) % 26 + 'a');
                    plain.append(dec);
                } else {
                    plain.append(c);
                }
            }
            System.out.println("k=" + k + ": " + plain);
        }
    }
}
