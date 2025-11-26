package ReviseJava.StringTest;

public class CharAtTest {
    public static void main(String arg[]){
        String firstName="Simmi";
        String lastName="Dubey";
        String fullName=firstName + " " + lastName;
        System.out.println(fullName.length());
        for (int i=0;i<fullName.length();i++) {
            System.out.println(fullName.charAt(i));
        }
    }
}
