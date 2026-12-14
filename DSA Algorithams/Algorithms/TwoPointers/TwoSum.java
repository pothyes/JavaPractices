import java.util.Arrays;

class TwoSum{
    public static void main(String args[]){
        int arr[]={1,7,9,4,8};
        int target=15;
        Arrays.sort(arr);

        int left=0;
        int right=arr.length-1;
        int n;

        while(left<right){
           n= arr[left]+arr[right];

           if(n==target){
            System.out.println(arr[left]+""+arr[right]);
            break;
           }
            else if(n<target){
                left++;
            }else{
                right--;

            }
           
        }

    }
}
        