package ReviseJava.designPattern;

public class AadharMain {
    public static void main(String arg[]){
        AadharCard original=new AadharCard(
                " Rahul kumar",
                " 1234-5678-9876",
                " Delhi"
        );

        AadharCard copy = original.clone();

        AadharCard copy1=original.clone();

        System.out.println("Original Aadhar");
        original.showDetails();
        System.out.println("\n Photocopy1");
        copy.showDetails();
        System.out.println("\nPhotocopy2");
        copy1.showDetails();
        System.out.println("\nAre they same object? " + (original == copy1));

    }
}
