package problems;

import java.util.Scanner;

public class Digit_count {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        System.out.println(digit(a));

        
    }
    public static int digit(int num){
        int last_digit=num;
        int count=0;
        while(num!=0){
            last_digit=num%10;
            if(last_digit>5){
                count++;
            }
            num=num/10;
        }
        return count;
    }
}
