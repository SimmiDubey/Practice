package ReviseJava.designPattern;

public class MainTest {
    public static void main(String arg[]){

        PrimeMinister p=PrimeMinister.getPrimeMinister();
        PrimeMinister p2=PrimeMinister.getPrimeMinister();
        p.addressNation();
        System.out.println(p==p2);
    }
}
