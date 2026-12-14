import java.util.Scanner;

class sum{
    public static void main(String args[]){
        int arr[]=new int[10];
        Scanner scan=new Scanner(System.in);
        int sum=0;
        System.out.println("Enter a 10 values ");
        for(int i=0;i<arr.length;i++){
            arr[i]=scan.nextInt();
        }
        System.out.print("Even numbers :");
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                System.out.print(+arr[i]+"  ");
                sum+=arr[i];
            }
        }
        System.out.println("\n The total Even Number Value:"+sum);
    }
}