package java8practice;

import java.util.Arrays;
import java.util.List;

public class UpperCase {
    public static void main(String arg[]){
        List<String>element = Arrays.asList("sam","nam","mack","mon");
        List<String> em =element.stream()
                .map(name->name.toUpperCase())
                .toList();
        System.out.println(em);
    }
}
