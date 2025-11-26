package java8practice;

import java.util.Arrays;
import java.util.List;

public class StartWithATest {
    public static void main(String arg[]){
        List<String>element = Arrays.asList("Aman","Ajeet","Ruchi");
        List<String>el = element.stream()
                .filter(n->n.startsWith("A"))
                .toList();
        System.out.println(el);
    }
}
