package Arrays.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class FirstPosition {
    public static void main(String arg[]){
        List<String>list=new ArrayList<String>();
        list.add("Red");
        list.add("blue");
        list.add("black");
        list.add("purple");
        System.out.println(list);
        list.add(0,"Pink");
        list.add(4,"green");
        System.out.println(list);
    }
}
