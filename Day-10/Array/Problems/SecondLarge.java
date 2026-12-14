public class SecondLarge {
    public static void main(String[] args) {
        int arr[]={10,18,8,39,40,25,30,30,31};
        
            int first=Integer.MIN_VALUE;
            int second=arr[0];

        
            for(int i=1;i<arr.length;i++){
                if(arr[i]>first){
                    second=first;
                    first=arr[i];
                }
                else if(arr[i]>second && arr[i]!=first){
                    second=arr[i];
                }
            }
                System.out.println(second);
    }
}
