public class sumSorted {
    public static void main(String[] args) {
        int n=10;
        int arr[]={1,2,3,4,5,6,7,8};

        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length;j++){
                if(arr[i]+arr[j]==10){
                    System.out.println(arr[i]+" + "+arr[j]+" = "+n);
                    
                }
                break;
            }
        }
    }
}
