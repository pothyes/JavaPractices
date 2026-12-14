class sumsub{
    static boolean check (int arr[]){
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
            }
            if(sum==0){
                return true;  
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[]={1,3,3,-7};
        if(check(arr)){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}