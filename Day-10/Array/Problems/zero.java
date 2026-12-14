public class zero {
    public static void main(String[] args) {
        int arr[]={1,4,6,0,8,1,2};
        int start=0;
        int end=arr.length-1;
        

        while(start<end){
            if(arr[end]==0){
                
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                
                
            
                end--;
            }
            start++;
        }
        for(int temp:arr){
            System.out.println(temp);
        }
    }
}
