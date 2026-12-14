import java.util.Scanner;

public class larger {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a two diffrent number");
        int num1=scan.nextInt();
        int num2=scan.nextInt();
        System.out.println(larger(num1, num2));

    }
    public static String larger(int a,int b){
        if(a<b){
            return "b is greater";
        }
        else{
            return" is grater";
        }
    }
}
