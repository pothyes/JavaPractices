public class Dupicate {
    public static void main(String[] args) {
        int arr[]={4,2,3,7,9,4};
        int n=arr.length;
       
        
        
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.println("Duplicate : "+arr[i]);
                }
            }
                

        }   
        

    }
}

