package ReviseJava;

import java.util.Scanner;

public class ReverseTest {
    public static void main(String arg[]){

        Scanner sc =new Scanner(System.in);
        int f=1;
        int n= sc.nextInt();
        for(int i=1;i<=n;i++){
            f=f*i;
            System.out.println(f);


        }
    }
}
