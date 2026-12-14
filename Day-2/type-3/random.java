import java.util.Scanner;

public class random {
    public static void main(String[] args) {
        random obj=new random();
        System.out.println(obj.random_num());
        
    } 
    public int random_num(){
        Scanner scan=new Scanner(System.in);
       int random = (int)(Math.random() * 100) + 1;
        return random;
    }   
}
