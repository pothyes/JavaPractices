public class maximumSub {
    public static void main(String[] args) {
        int arr[]={1,-12,3,4};
        int min=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                    int sum=0;
                for(int k=i;k<=j;k++){
                    sum=sum+arr[k]; 
                    
                    }
                    if(sum<min){
                        
                        min=sum;
                    }  
            }
            }
            System.out.println(min);
        }
    }

