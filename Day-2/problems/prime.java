import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        if(isprime(a)){
            System.out.println("prime number");
        }
        else{
            System.out.println("its not prime");
        }
    }
    public static boolean isprime(int num){
        if(num<1 || num==1){
            return false;
        }
        for(int i=2;i<num;i++){
            if(num%i==0){
               return false;
            }
        }
        return true;
    }
}
