package ReviseJava;

abstract class Employee {
    String companyName;
    Employee(){
        companyName="bluethinkinc.com";
        System.out.println("its calling constructor");
    }
}

 class Developer extends Employee{
    String tech;
    Developer(String tech){
        this.tech=tech;
        System.out.println("Developer constructor called");
    }
    void showDetails(){
        System.out.println("company "+ companyName);
        System.out.println("tech "+ tech);
    }
    public static void main(String arg[]){
        Developer d= new Developer("java");
        d.showDetails();
    }
 }
