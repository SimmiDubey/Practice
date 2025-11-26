package ReviseJava;

public class HollowRectangle {
    public static void main(String arg[]) {
        int n = 5;
        int n1 = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n1; j++) {
                if (i == 1 || j==1 || i==n || j==n1){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

}