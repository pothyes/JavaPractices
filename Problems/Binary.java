import java.util.Scanner;

class Binary{
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int sum=0;
        int digit=0;
        int place=1;
        while(n!=0){
            digit=n%2;
            sum=sum+digit*place;
            n=n/2;
            place=place*10;

        }
        System.out.println(sum);
    }
}