package problems;

import java.util.Scanner;

public class num_fillter {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        num_fillter obj=new num_fillter();
        System.out.println(obj.filter(a));

    }
    public int filter(int num1){
        int result=0;
        for(int i=0;i<=num1;i++){
            if(i%3==0 && i%2!=0){
                result=result+i;
            }
        }
        return result;
    }
}
