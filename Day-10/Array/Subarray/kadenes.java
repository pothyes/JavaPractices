public class kadenes {
    public static void main(String[] args) {
        int arr[]={1,7,-1,-8,9,5};
        int maxsum=arr[0];
        int currentsum=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>currentsum+arr[i]){
                currentsum=arr[i];
            }
            else{
                currentsum=currentsum+arr[i];
            }

            if(maxsum>currentsum){
                maxsum=currentsum; 
            }
        }
        System.out.println(maxsum);
    }
}
