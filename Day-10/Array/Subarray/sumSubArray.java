

public class sumSubArray {
    boolean subArray(int arr[]){
        boolean yes=false;
    
        for(int i=0;i<arr.length;i++){
             int sum=0;
            
            for(int j=i;j<arr.length;j++){
                sum=arr[j]+sum;
                System.out.println(sum);
                if(sum==0){
                return yes=true;
            }
            }
                }
                 return yes;
                  
            }
           

    
    public static void main(String[] args) {
        int arr[]={1,2,-2,3};
        sumSubArray s=new sumSubArray();
        
        
        if(s.subArray(arr)){
            System.out.println("TRUE");
        }
        else{
            System.out.println("False");
        }

    }
}
