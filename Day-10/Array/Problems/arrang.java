public class arrang {
    public static void main(String[] args) {
        int arr[]={1,2,3,-1,8,-5};

        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
            System.out.print(arr[i]);
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
            System.out.print(arr[i]);
            }
        }    }
}
