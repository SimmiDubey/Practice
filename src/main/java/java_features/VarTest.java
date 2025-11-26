package java_features;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class VarTest{
    public static void main(String arg[])throws Exception{
        var reader=new InputStreamReader(System.in);
        var b=new BufferedReader(reader);
        var names=new ArrayList<>();
        names.add(b.readLine());
        names.add(b.readLine());
         var num=9;
         var pi=3.14;
        System.out.println(names);
    }

}
