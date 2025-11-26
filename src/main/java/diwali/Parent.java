package diwali;

public class Parent {
    public void show(){
        System.out.println("testing..");
    }
    void display(){
        System.out.println("calling");
    }
}
 class Child extends Parent{
    public void show(){
        System.out.println("Overriding");
    }
    void display(){
        System.out.println("Overriding1");
    }
    public static void main(String arg[]){
        Parent c=new Child();
        c.show();
        c.display();
    }
 }
