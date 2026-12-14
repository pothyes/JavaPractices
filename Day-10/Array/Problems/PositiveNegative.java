public class PositiveNegative {
    public static void main(String[] args) {
        int arr[]={1,2,3,9,6-16,8,-2,-5,0};
        int positive=0;
        int negative=0;
        int zeross=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                positive++;
            }
            else if(arr[i]<0){
                negative++;
            }
            else{
                zeross++;
            }
        }
        System.out.println("Positive : "+positive);
        System.out.println("Negative : "+negative);
        System.out.println("Zeross : "+zeross);
    }
}
