package ReviseJava.StringTest;

public class CompareTest {
    public static void main(String arg[]){
        String name="simmi";
        String name1="hello";
        System.out.println(name.compareTo(name1));

        //name> name1 : +ve value
        //name<name1 : -ve value
        //name==name1: 0 value
//        if(name1.compareTo(name)==0){
//            System.out.println("String are equals");
//        }
//        else {
//            System.out.println("String are not equal");
//        }

        if(name.compareTo(name1) > 0){
            System.out.println("name is greater then");

        }
        else{
            System.out.println("Name is lesser then a");
        }

    }
}
