package ReviseJava.designPattern;

public class PrimeMinister {
    private static PrimeMinister pm;

    private PrimeMinister(){
        System.out.println("PrimeMinister appointed");
    }
    public static PrimeMinister getPrimeMinister(){
        if(pm==null){
            pm=new PrimeMinister();
        }
        return pm;
    }
    public void addressNation(){
        System.out.println("Addressing the nation");
    }
}
