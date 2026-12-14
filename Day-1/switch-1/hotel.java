import java.util.Scanner;

public class hotel {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        
        System.out.println("1.idli" + "2.dosa"+  "3.Biryani"+"4.paroata");

        char food=scan.next().charAt(0);
        switch(food){
            case '1':
                System.out.println("idli order succesfull");
                break;
            case '2':
                System.out.println("dosa order succesfull");
                break;
            case '3':
                System.out.println("biryani order succesfull");
                break;
            case '4':
                System.out.println("paraota order succesfull");
                break;
        }
    }
}
