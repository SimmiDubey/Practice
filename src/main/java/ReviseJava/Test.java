package ReviseJava;

interface A {
    void show();
}
 interface B{
    void show();
 }
 class Test implements A,B{

     @Override
     public void show() {
         System.out.println("hello interface");
     }
         public static void main(String arg[]){
             Test t =new Test();
             t.show();


     }
 }
