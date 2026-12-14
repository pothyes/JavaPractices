import java.util.Scanner;

public class count_down {
   public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
    int a=scan.nextInt();
    count_down obj=new count_down();
    
    obj.count(a);
   }
   public void count(int num){
    int count=0;
    for(int i=1;i<=num;i++){

        if(i%2!=0&&i%5!=0){
            System.out.print(i+", ");
            count++;
        }
       
    }
     System.out.println("Total counters is"+count);
   }
}
