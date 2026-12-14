import java.util.InputMismatchException;
import java.util.Scanner;

public class PinVerification {
    static int Realpin=1234;
    public static void checkPin(int pin) throws InputMismatchException{
        if(Realpin!=pin){
            throw new InputMismatchException("Invalid Pin");
        }
        else{
            System.out.println("Pin Granted");
        }

    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        try{
            int pin=scan.nextInt();
            checkPin(pin);

        }catch(InputMismatchException  e){
            System.out.println(e.getMessage());
        }
    }
}
