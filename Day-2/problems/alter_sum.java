import java.util.Scanner;

public class alter_sum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num1=scan.nextInt();
        int num2=scan.nextInt();
        alter_sum obj=new alter_sum();

        System.out.println(obj.sum(num1,num2));
    }
    public int sum(int start,int stop){
        int add=0;
        int sub=0;
        for(int i=start;i<=stop;i++){
            if(i%2==0){
                add=add+i;
            }
            else{
                sub=sub+i;
            }

        }
        int total= add-sub;
        return total;
    }
}
