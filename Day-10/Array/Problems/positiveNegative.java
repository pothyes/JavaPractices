public class positiveNegative {
    public static void main(String[] args) {
        int arr[]={1,2,3,-1,2,-23,46};

        int start=0;
        int end=arr.length-1;
        while(start<end){
            if(arr[start]<0){
                   start++;
            }
            else if(arr[end]>0){
                    end--;    
                }
                else{
                    int temp=arr[start];
                    arr[start]=arr[end];
                    arr[end]=temp;
                    start++;
                    end--;
                }
            }
            for(int temp:arr){
                System.out.println(temp);
            }           
        }
    }


