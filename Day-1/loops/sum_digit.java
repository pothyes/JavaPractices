package loops;

import java.util.Scanner;

public class sum_digit {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int sum=0;
        do{
             int last_digit=n%10;
             sum=sum+last_digit;
             n=n/10;

        }while(n>0);
        System.out.println(sum);
        
    }
}
        
    