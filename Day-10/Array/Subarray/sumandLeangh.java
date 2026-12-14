class sumandLeangh{
    public static void main(String args[]){
        int arr[]={1,-5,2,3,4,};
        int max=Integer.MIN_VALUE;
        int start=0;
        int end=0;
        for(int i=0;i<arr.length;i++){
           
            for(int j=i;j<arr.length;j++){
                 int sum=0;
                for(int k=i;k<=j;k++){
                    sum=arr[k]+sum;
                if(max<sum){
                    max=sum;
                    start=i;
                    end=j;
                }
            }
            }
        }
        System.out.println("["+start+" , "+end +" ] "+" = "+max);
    }
}