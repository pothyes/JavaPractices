package problems;

import java.util.Scanner;

public class perfect_number {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        perfect_number obj=new perfect_number();
        int result=obj.perfect(a);
        if(result==a){
            System.out.println("perfectnumber");
        }
        else{
            System.out.println("not a perfect number");
        }
    }
    public int perfect(int num){
        int i=1;
        int result=0;
        do{
            if(num%i==0){
                result+=i;
                System.out.println(result);
            }
            i++;
            
        }while(result<num);
        return result;
 }
}
