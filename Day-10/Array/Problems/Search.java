import java.util.Scanner;

public class Search {
    public static void main(String[] args) {
        int arr[]={1,2,3,5,6,3,99,2,2,4,56,7,67,5,18,3};

        Scanner scan=new Scanner(System.in);
        boolean  found=false;
        System.out.println("Enter a search Element");
        int k=scan.nextInt();

        for(int i=0;i<arr.length;i++){
            if(arr[i]==k){
                found=true;
            }
        }
        if(found){
            System.out.println("ELement Availble");
        }
        else{
            System.out.println("Element not availbe");
        }
    }
}
