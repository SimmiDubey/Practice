package Arrays.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class UpdateElement {
    public static void main(String arg[]){
        List<String>list=new ArrayList<>();
        list.add("pink");
        list.add("blue");
        list.add("green");
        System.out.println(list);
        list.set(2,"yellow");
        list.set(1,"red");
        System.out.println(list);
    }
}
