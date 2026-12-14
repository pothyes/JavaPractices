package loops;

import java.util.Scanner;

public class multiplication {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Entea your table");
        int n=scan.nextInt();

        for(int i=1;i<=10;i++){
            System.out.println(i+"X"+n+"="+i*n);
        }
    }
}
