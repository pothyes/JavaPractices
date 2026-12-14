public class order {
    public static void main(String[] args) {
        char arr[]={'a','b','c','d','f'};

        for(char ch='a';ch<='f';ch++){
            boolean found =false;

            for(int i=0;i<arr.length;i++){
                if(arr[i]==ch){
                    found=true;
                    break;
                }
                 
            }
            if(found==false){
                System.out.println("Missing Letter :"+ch);
            }
           
        }
        

    }
}

