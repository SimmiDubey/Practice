package ReviseJava;

abstract class AbstractTest {
    abstract void show();

}
abstract class Atest extends AbstractTest {
    void show() {
        System.out.println("hello abstract");
    }

}
class MainTest {
    public static void main(String arg[]){
        MainTest t=new MainTest();

    }

}
