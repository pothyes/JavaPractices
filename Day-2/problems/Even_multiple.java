package problems;

import java.util.Scanner;

public class Even_multiple {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num1=scan.nextInt();
        Even_multiple obj=new Even_multiple();
        int final_result=obj.Eve_mul(num1);
        System.out.println(final_result);
    }
    public int Eve_mul(int num1){
        int result=1;
        for(int i=1;i<=num1;i++){
            if(i%2==0){
                result=result*i;
            } 
            
        }
        return result;
    }
}
