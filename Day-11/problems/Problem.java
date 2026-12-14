import java.util.Arrays;
import java.util.Scanner;

public class Problem {
    public static void main(String[] args) {
        int arr[]=new int[5];
        Arrays.fill(arr,10);
        System.out.println(Arrays.toString(arr));

      
        String s="hello World";

        String Replace=s.replace('o', 'a');
        System.out.println("Replace : "+Replace);
        if(s.startsWith("hello", 0)){
            System.out.println("true");
        }
        else{
            System.out.println("False");
        }

        if(s.endsWith("World")){
            System.out.println("true");
        }
        else{
            System.out.println("False");
        }

    }
}
