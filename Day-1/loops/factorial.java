package loops;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter a number");
        int n=scan.nextInt();
        int i=1;
        int sum=1;
        while(i<=n){
            sum=sum*i;
            i++;
            

        }
        System.out.println(sum);
    }
}
