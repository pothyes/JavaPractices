import java.util.Scanner;

public class Occurances {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,1,2,3,7,2,65,4,3,2,2,3,19,4,4,3};
        int count =0;
        System.out.println("Enter a element : ");
        Scanner scan=new Scanner(System.in);
        int k=scan.nextInt();

        for(int i=0;i<arr.length;i++){
            if(arr[i]==k){
                count++;
            }
        }
        System.out.println(k +"  -  "+count+"Times");
    }
}
