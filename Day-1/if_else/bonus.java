import java.util.Scanner;

public class bonus {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your salary");

        int salary=scan.nextInt();
        if(salary>50000){
            System.out.println("Bonus is eligible");
        }
        else{
            System.out.println("bonus noot availble");
        }
    
    }
}
