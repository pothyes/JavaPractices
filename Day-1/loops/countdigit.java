import java.util.Scanner;

public class countdigit{
    public static void main(String[] args) {
        int count=0;
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();

        for(int i=n;i!=0;i=i/10){
            count++;
        }
        System.out.println(count);
    }
}