package nested_if;

import java.util.Scanner;

public class marrage_age {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your gender 1.male 2.female");
        char gender=scan.next().charAt(0);
       
        switch (gender) {
            
            case '1':
                 System.out.println("Enter you age");
                int age=scan.nextInt();

                if(age>21){
                    System.out.println("your are marrying age");
                }
                else{
                    System.out.println("you are not marriying age");
                }
                break;
            case '2':
                 System.out.println("Enter you age");
                int w_age=scan.nextInt();


                if(w_age>18){
                    System.out.println("your age marrage age");
                }
                else{
                    System.out.println("your are not marrage age");
                }
                break;
            default:
                System.out.println("please give a correct value");
            }
        }

        
        
        
        
    }

