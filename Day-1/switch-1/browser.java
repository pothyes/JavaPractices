import java.util.Scanner;


public class browser {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        System.out.println("enter a using a browser....(1-4)");
         char n=scan.next().charAt(0);
       
    
        switch (n) {
            case '1':
                System.out.println("You choose Chrome browser");
                break;
             case '2':
                System.out.println("You choose firefox browser");
                break;
             case '3':
                System.out.println("You choose edge browser");
                break;
             case '4':
                System.out.println("You choose safari browser");
                break;
            default:
                 System.out.println("sorry ...");
                 break;
        }


        
    
    }
}
