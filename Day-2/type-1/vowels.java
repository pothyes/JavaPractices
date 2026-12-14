import java.util.Scanner;

public class vowels {
    public static void main(String args[]){
        vowels obj=new vowels();
        obj.print_vowels();

    }
    public void print_vowels(){
        Scanner scan=new Scanner(System.in);
        String word=scan.nextLine().toLowerCase();
        String output=" ";
        
        
        
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                System.out.println(ch);
            }
        }

    }
}
