package java8practice;

import java.util.Arrays;
import java.util.List;

public class CountElement {
    public static void main(String arg[]){
        List<Integer>num = Arrays.asList(23,45,56,54,52,12,1);
        List<Integer>count = num.stream()
                .filter(c-> c>50)
                .toList();
        System.out.println(count);
    }
}
