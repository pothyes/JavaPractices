package loops;

import java.util.Scanner;

public class do_1 {
    public static void main (String[] args){
        Scanner scan=new Scanner(System.in);
        char c;
       
        do{
            c=scan.next().charAt(0);
             
          switch(c){
            
            case '1':
                System.out.println("1.good");
                break;
            case '2':
                System.out.println("2.bad");
                break;
            case '3':
                System.out.println("3.avg");
                break;
            case '4':
                System.out.println("4.exit");
                break;

          }
        } while(c!='4');
    }
}
