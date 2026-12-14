package loops;

import java.util.Scanner;

public class Armstrong {
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int ang=n;
        int count=0;
        int armstrong=0;
        int value=1;
        int temp=n;

        do{
            count++;
            temp=temp/10;
        }while(temp>0);
        
        do{
            int last=n%10;
            value=(int)Math.pow(last, count);
            armstrong=armstrong+value;  
            n=n/10;
        }while(n>0);
    
        if(ang==armstrong){
            System.out.println("the number is a anagram");
        }
        else{
            System.out.println("its not a angaram");
        }
    }
}
