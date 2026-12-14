import java.util.Arrays;

public class Diffrence {
    public static void main(String[] args) {
        int arr[]={1,7,5,3,5};
        Arrays.sort(arr);
        int target=2;
        int left=0;
        int right=arr.length-1;
        int sum;

        while(left<right){
            sum=arr[right]-arr[left];

            if(sum==target){
                System.out.println(arr[left]+","+arr[right]);
                break;
            }
            else if(sum<target){
                left++;
            }else{
                right--;
            }
        }
    }
}
