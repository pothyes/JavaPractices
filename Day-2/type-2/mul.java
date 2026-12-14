import java.util.Scanner;

public class mul {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        
        table(23);
        table(15);
        int z=scan.nextInt();
        table(z);
    }
    public static void table(int n){
        for(int i=1;i<=10;i++){
            System.out.println(i+"x"+n+"="+i*n);
        }
    }
}
