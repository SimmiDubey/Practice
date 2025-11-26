package ReviseJava.designPattern;

public class AadharCard implements Cloneable{
    private String name;
    private String aadharno;
    private String address;

    public AadharCard(String name,String aadharno,String address){
        this.name=name;
        this.aadharno=aadharno;
        this.address=address;
    }
    public AadharCard clone(){
        try{
            return (AadharCard) super.clone();
        }catch (CloneNotSupportedException e){
            return null;
        }
    }
    public void showDetails(){
        System.out.println("Name"+name);
        System.out.println("Aadharno"+aadharno);
        System.out.println("Address"+address);
    }
}
