import java.util.Scanner;

public class odd {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        odd obj=new odd();
        obj.print_odd(a);
        

    }   
    public  void print_odd(int num){
        for(int i=0;i<=num;i++){
            if(i%2==1){
                System.out.println(i);
            }
        }
    }
}
