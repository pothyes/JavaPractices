class kadenas{
    public static void main(String[] args) {
        int arr[]={1,2,3,-6,6,9,-2};
        int maxsum=arr[0];
        int currentsum=arr[0];
        for(int i=1;i<arr.length;i++){
            currentsum=Math.max(arr[i],currentsum+arr[i]);
            maxsum=Math.max(maxsum, currentsum);
        }
        System.out.println(maxsum);
        String s1="Hello";
        String s2="Hello";
        System.out.println(s1==s2);
        
    }
}