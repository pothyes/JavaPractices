public class EvenOdd {
    public static void main(String[] args) {
        int arr[]={1,2,4,7,9,5,3,2,99,108};
        int odd=0;
        int even=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Odd : "+odd);
        System.out.println("Even : "+even);
    }
}
