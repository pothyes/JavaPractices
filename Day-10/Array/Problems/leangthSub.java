public class leangthSub {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};

        for(int i=0;i<arr.length;i++){
           
            for(int j=i;j<arr.length;j++){
                 int count=0;
                for(int k=i;k<=j;k++){
                    count++;
                
                }
            
                System.out.print (count+" ,");
            }
           
        }
    }
}
