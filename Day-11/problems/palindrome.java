import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        String Reverce="";
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            Reverce=Reverce+ch;

        }
        System.out.println(Reverce);
        if(Reverce.equals(s)){
            System.out.println("Palindrom");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
