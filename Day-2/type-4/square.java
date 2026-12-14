import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        square obj=new square();
        int result=obj.ad_square(a);
        System.out.println("The square value is "+result);
    }
    public int ad_square(int num1){
        return num1*num1;
    }
}
