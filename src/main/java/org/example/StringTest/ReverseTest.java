package org.example.StringTest;

import static java.lang.System.out;

public class ReverseTest {
    public static void main(String[] args) {
        String str = "123";
        out.println(reverse(str));
    }

    public static String reverse(String in) {
        if (in == null) {
            throw new IllegalArgumentException("Null is not a valid input");
        }

        StringBuilder reversed = new StringBuilder();
        char[] ch = in.toCharArray();
        for (int i = ch.length - 1; i >= 0; i--) {
            reversed.append(ch[i]);
        }

        return reversed.toString();
    }
}
