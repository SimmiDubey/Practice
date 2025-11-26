package java_features;

public class SwitchExpressionTest {
    public static void main(String arg[]){
        String day="sat";
        String time="";

       time = switch (day){
           case "sat" , "sun": yield "6am";
           case "wed": yield "7am";
           default : yield "8am";
        };
        System.out.println(time);
    }
}
