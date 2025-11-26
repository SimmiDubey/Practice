package ReviseJava;

import java.util.Scanner;

public class EvenOddTest {
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        int num= sc.nextInt();
        if (num%2==0){
            System.out.println("Even no");
        }
        else {
            System.out.println("Odd no");
        }
    }
}
