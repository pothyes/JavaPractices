package if_elseif_else;

import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a student mark-1");
        int mark1=scan.nextInt();
        System.out.println("Enter a mark-2");
        int mark2=scan.nextInt();
        System.out.println("Enter a mark-3");
        int mark3=scan.nextInt();
        int add=mark1+mark2+mark3;
        int result=add/3 ;

        if(result>=90){
            System.out.println("distinktion");
        }
        else if(result>=70 && result<90){
            System.out.println("first class");
        }
        else if(result>50 && result<70){
            System.out.println("second class");
        }
        else{
            System.out.println("Fail");
        }
        
    }
}
