import java.util.Arrays;

public class UniqeElement {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,19,3,3,4,5,2,21};
        
        int i=0;
        int j=1;
        Arrays.sort(arr);
    
        while(j<arr.length){
            if(arr[i]!=arr[j]){
                 i++;
              arr[i]=arr[j];
            }
            j++;
        }
        for(int k=0;k<=i;k++){
            System.out.print(arr[k]+",");
        }
          
        }
    
}
