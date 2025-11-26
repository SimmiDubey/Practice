package ReviseJava;

import java.util.Scanner;

public class ConditionsTest {
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        int age= sc.nextInt();
        if(age>18){
            System.out.println("You are adult");
        }
        else{
            System.out.println("you are not adult");
        }
    }
}
