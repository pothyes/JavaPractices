import java.util.Scanner;

class ATMwithdraw{
    public static void main(String[] args) {
      System.out.println("Enter a Withdraw Amount");
      Scanner  scan=new Scanner(System.in);
      try{
         int amount=scan.nextInt();
         System.out.println(amount+" Has been withdraw");
    }catch(Exception e){
        System.out.println(e);
        System.out.println("Invalid Input : "+e);
    }finally{
        System.out.println("Process Completed");
    }
    }
}