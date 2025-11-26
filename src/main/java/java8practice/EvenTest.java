package java8practice;


import java.util.Arrays;
import java.util.List;

public class EvenTest {
    public static void main(String arg[]){
        List<Integer>num = Arrays.asList(2,4,7,8,10,12,14,13,17);
        List<Integer>even=num.stream()
                .filter(n->n%2==0)
                .toList();
        System.out.println(even);
    }
}
