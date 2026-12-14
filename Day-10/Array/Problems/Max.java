public class Max {
    public static void main(String[] args) {
        int arr[]={-50, -10, -20, -5};
        int max=0;
  for(int j=1;j<arr.length;j++){
    if(arr[max]<arr[j]){
        max=j;
    }
  }


       System.out.println("Maximum : "+arr[max]);
}
}
