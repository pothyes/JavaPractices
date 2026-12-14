import java.util.Scanner;

public class multiplcation {
    public static void main(String[] args) {
        multiplcation obj=new multiplcation();
        obj.mul();
    }
    public void mul(){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter a number");
        int n=scan.nextInt();

        
        for(int i=1;i<=10;i++){
            System.out.println(i+""+"x"+n+"="+i*n);
        }
    }
}
