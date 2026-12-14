import java.util.Scanner;

class Duplicate{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Word");

        String s=scan.nextLine();
       
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
             int count=0;
            for(int j=0;j<s.length();j++){
                if(ch==s.charAt(j)){
                    count++;
                }
            }
            if(count>1){
                System.out.println(ch);
            }
        }
        

    }
}