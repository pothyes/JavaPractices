public class Minimu {
    public static void main(String[] args) {
        int arr[]={10,47,-29,29,20,1,14};
        int min=0;
  for(int j=1;j<arr.length;j++){
    if(arr[min]>arr[j]){
        arr[min]=arr[j];
    }
  }


       System.out.println("Maximu : "+arr[min]);
}
}
