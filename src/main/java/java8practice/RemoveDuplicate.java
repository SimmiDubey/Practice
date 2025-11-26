package java8practice;

import java.util.Arrays;
import java.util.List;

public class RemoveDuplicate {
    public static void main(String arg[]){
        List<Integer>num = Arrays.asList(1,1,2,3,3,4,1,5,6,3);
        List<Integer>duplicate = num.stream()
                .distinct()
                .toList();
        System.out.println(duplicate);
    }
}
