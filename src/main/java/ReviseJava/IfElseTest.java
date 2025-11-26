package ReviseJava;

import java.util.Scanner;

public class IfElseTest {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a == b) {
            System.out.println("equal");
        } else if (a > b) {
            System.out.println("a is greater then");
        }
        else {
            System.out.println("a is lesser than b");
        }
    }
}




