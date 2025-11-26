package Exception;
class InValidAgeException extends RuntimeException{
     public InValidAgeException(String msg){
         super(msg);
     }
 }
public class ValidatorAge {

    public static void ValidateAge(int age) throws InValidAgeException{
        if (age<18){
            throw new InValidAgeException("You must be 18 or above to vote");
        }
        else{
            System.out.println("Age valid for the vote,you can vote");
        }
    }
    public static void main(String arg[]){
        try{
            ValidateAge(19);
        }
        catch (InValidAgeException e){
            System.out.println("Exception cought"+ e.getMessage());
        }
        System.out.println("program continue ");
    }
}
