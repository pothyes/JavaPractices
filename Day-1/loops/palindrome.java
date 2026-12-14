package loops;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int reverse=0;

        while(n>0){
           int last_digit=n%10;
           reverse=(reverse*10)+last_digit;
           n=n/10;
        }
        System.out.println(reverse);
        if(n==reverse){
            System.out.println("its a palindrome");
        }
        else{
            System.out.println("its not a palindrome");
        }
    }
}
