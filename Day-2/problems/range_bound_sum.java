import java.util.Scanner;

public class range_bound_sum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        range_bound_sum obj=new range_bound_sum();
         int result=obj.bound_sum(a,b);
         System.out.println(result);
    }
    public int bound_sum(int start,int stop){
        int sum=0;
        for(int i=start;i<=stop;i++){
            if(i%4==0){
                System.out.println(i+", ");
                sum=sum+i;
            }
        }
        return sum;
    }
}
