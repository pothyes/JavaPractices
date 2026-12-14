import java.util.*;
class method_1{
    public static void main (String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter a num1: ");
        int num1=scan.nextInt();
        System.out.println("Enter a number 2 ");
        int num2=scan.nextInt();
        int Addition=add(num1,num2);
        

        System.out.println("add :"+Addition);
        System.out.println("sub :"+sub(num1,num2));
        System.out.println("mul :"+mul(num1,num2));
        System.out.println("div :"+div(num1,num2));

    }
    public static int add(int a,int b){
            return a+b;
    }
    public static int sub(int a,int b){
        return a-b;
    }
    public static int mul(int a,int b){
        return a*b;
    }
    public static int div(int a,int b){
        return a/b;
    }

        }
    
