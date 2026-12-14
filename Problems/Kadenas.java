public class Kadenas {
    public static void main(String[] args) {
        int arr[]={1,2,-2,4};
        int max=arr[0];
        int current=arr[0];

        for(int i=1;i<arr.length;i++){
            
              if(arr[i]>current+arr[i]){
                current=arr[i];
              }
              else{
                current=arr[i]+current;
              }
              if(max<current){
                max=current;
              }
        }
        System.out.println(max);
    }
}
