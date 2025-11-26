package Arrays.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class RetrieveElement {
    public static void main (String arg[]){
        List<String>list=new ArrayList<>();
        list.add("pink");
        list.add("black");
        list.add("white");
        list.add("purple");
        System.out.println(list);
        System.out.println(list.get(0));
        String element =list.get(0);
        System.out.println(element);

    }

}
