import java.util.Scanner;

class Vowels{
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);

        String name=scan.nextLine();
        int vowels=0;
        int constant=0;
        
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            if(ch=='a' ||ch=='e'|| ch=='i'|| ch=='o'|| ch=='u' ){
                
                vowels++;
            }
            else{
                constant++;
            }
            
        }
        System.out.println("COnstants : "+constant);
        System.out.println("Vowels : "+vowels);


    }
}