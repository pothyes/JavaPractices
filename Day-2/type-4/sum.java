import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        sum obj=new sum();
        System.out.println(obj.Addition(a, b));
    }   
    public int Addition(int a ,int b){
        return a+b;
    } 
}
