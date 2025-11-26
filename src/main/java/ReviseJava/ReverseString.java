package ReviseJava;

public class ReverseString {
    public static void main(String arg[]){
        String str="My name is simmi";
        String[] word= str.split(" ");

        String reversed="";

        for(int i= word.length-1;i>=0;i--){
            reversed += word[i] + " ";
        }
        System.out.println(reversed);
    }
}
