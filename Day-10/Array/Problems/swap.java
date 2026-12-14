public class swap {
   static void Reverce(int arr[],int start,int end){
        while(start<end){
            int temp=arr[start];
             arr[start]=arr[end];
             arr[end]=temp;

             start++;
             end--;

        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};

        int n=3;
        
        Reverce(arr,0,n-1);
        Reverce(arr, n ,arr.length-1);
        Reverce(arr, 0, arr.length-1);
        
        for(int temp:arr){
            System.out.print(temp+" ");
        }
        System.out.println();
        
        int arr1[]={1,2,3,4,5,6};
            Reverce(arr1, 0, arr.length-1);
            Reverce(arr1, 0, n-1);
            Reverce(arr1, n-1, arr.length-1);


            for(int temp:arr1){
            System.out.print(temp+" ");
        }
        
    }

}
