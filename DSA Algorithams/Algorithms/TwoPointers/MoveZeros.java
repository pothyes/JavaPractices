import java.util.Arrays;

public class MoveZeros {
    public static void main(String[] args) {
        int arr[]={0,1,0,2,0,5,0,4,0,0};
      
        int i=0;

        for(int j=0;j<arr.length;j++){
            if(arr[j]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;

            i++;
            }
            
        }
        System.out.println(Arrays.toString(arr));

        int a=10;
        int b=12;
        a=a+b;j
        b=a-b;
        a=a-b;
        System.out.println(a+"  , "+b);

    
    }
    
}
