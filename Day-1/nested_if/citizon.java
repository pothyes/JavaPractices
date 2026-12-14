
package nested_if;
import java.util.*;

import java.util.Scanner;

public class citizon {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a age ");
        int age=scan.nextInt();
        if(age>18){
            System.out.println("Eligible for passport");
            }
             if(age<18){
                System.out.println("not eligible for vote");
        }
    }
}
