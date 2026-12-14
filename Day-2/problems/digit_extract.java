import java.util.Scanner;

public class digit_extract {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        digit_extract obj=new digit_extract();
        System.out.println(obj.Sum(a));
        
    }
    public int Sum(int num){
        int total=0;
        while(num!=0){
            int last_digit=num%10;
            total=last_digit+total;
            num=num/10;
        }

        return total;
    }
}
