import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        try{
            int mark1=scan.nextInt();
            int mark2=scan.nextInt();
            int mark3=scan.nextInt();
            int mark4=scan.nextInt();
            int mark5=scan.nextInt();
            int total=mark1+mark2+mark3+mark4+mark5;
            int result=total/5;
            System.out.println("result : "+result);
        }catch(Exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("process completed");
        }
    }
}
