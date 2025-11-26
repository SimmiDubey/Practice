package ReviseJava;

import java.util.Scanner;

public class CalculatorTest {
    public static void main(String arg[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter first number");
        int num= sc.nextInt();
        System.out.println("Enter second number");
        int num1=sc.nextInt();

        System.out.println("choice the options");
        System.out.println("1 for sum");
        System.out.println("2 for substraction");
        System.out.println("3 for multiplication");
        System.out.println("4 for division");

        int choice=sc.nextInt();
        int result;

        switch(choice){
            case 1:
                result=num+num1;
                System.out.println("sum " +result);
                break;

            case 2:
                result=num-num1;
                System.out.println("substraction "+result);
                break;

            case 3:
                result=num*num1;
                System.out.println("multiplication " +result);
                break;
            case 4:
                result= num/num1;
                System.out.println("division "+result);
        }


    }
}
