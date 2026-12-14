import java.util.Scanner;

public class calculater {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("1.add");
        System.out.println("2.sub");
        System.out.println("3.multiplication");
        System.out.println("4.division");
        System.out.println("5.exit");
        char c;
        System.out.println("Enter a number 1 and 2");
        int num1=scan.nextInt();
        int num2=scan.nextInt();
      

        do{
              c=scan.next().charAt(0);
             
               switch (c) {
            case '+':
                System.out.println(add(num1,num2));
                break;
            case '-':
                System.out.println(sub(num1,num2));
                break;
            case '*':
                System.out.println(mul(num1,num2));
                break;
            case '/':
                System.out.println(div(num1,num2));
                break;
            default:
                System.out.println("sorry i can't understand");
               }
        
        }while(c!='5');
        

    }
    public static int add(int a,int b){
        return a+b;
    }
     public static int sub(int a,int b){
        return a-b;
    }
    public static int div (int a,int b){
        return a/b;
    }
    public static int mul(int a,int b){
        return a*b;
    }

}
