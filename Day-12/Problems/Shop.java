import java.util.Scanner;

public class Shop {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String arr[]=new String[5];
        
        System.out.println("Enter a Product");

        for(int i=0;i<arr.length;i++){
            System.out.println("Enter a product : "+i);
            arr[i]=scan.nextLine();
        }
       
        for(int i=0;i<arr.length;i++){
            System.out.println(i+":"+arr[i]);
        }
        System.out.println("Enter a Product Index");

        try{
            int n=scan.nextInt();
            System.out.println("Product : "+arr[n]);
        }catch(Exception e){
            System.out.println("e");
            System.out.println("No Product choose");
        } finally{
            System.out.println("Visit again");
        }
    }
}
