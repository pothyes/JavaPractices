package if_elseif_else;

import java.util.Scanner;

public class grade {
    public static void main(String[] args) {
        System.out.println("Enter a student mark");
        Scanner scan=new Scanner(System.in);
        int mark=scan.nextInt();
        if(mark>=90){
            System.out.println("Grade A");
        }
        else if (mark>75 && mark<89) {
            System.out.println("Grade B");
        }
        else if(mark>50 && mark<75){
            System.out.println("Grade C");
        }
        else{
            System.out.println("fail");
        }
    }
}
