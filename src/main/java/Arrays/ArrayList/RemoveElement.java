package Arrays.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class RemoveElement {
    public static void main(String arg[]){
        List<String>list=new ArrayList<>();
        list.add("apple");
        list.add("banana");
        list.add("mango");
        list.add("pineApple");
        list.add("grapes");
        System.out.println(list);
        list.remove(3);
        System.out.println(list);

    }
}
