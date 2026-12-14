import java.util.Scanner;

public class Contact {
    public static void main(String[] args) {
        String arr[]=new String[5];
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a five Values");
        for(int i=0;i<arr.length;i++){
            arr[i]=scan.nextLine();
        }
        try{
            System.out.println("Enter a contact number");
            int n=scan.nextInt();
            System.out.println(arr[n]);
        }catch(Exception e){
            System.out.println("No contact itself");
            System.out.println(e);
        }
        finally{
            System.out.println("Contact serach completed");
        }

        
    }
}
