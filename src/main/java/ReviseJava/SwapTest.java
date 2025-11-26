package ReviseJava;

public class SwapTest {
    public static void main(String arg[]){
        int a=10;
        int b=20;
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swap " +"a="+ a +" " +"b=" +b);
    }
}
