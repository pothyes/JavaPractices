public class Missing {
    public static void main(String[] args) {
        int arr[]={'p','a','s','t'};
        boolean found=false;
        char ch;
        for( ch='p';ch<='t';ch++){
            for( int j=0;j<arr.length;j++){
                if(arr[j]!=ch) {
                    found = true;
                    break;
                }
            }
        }
        if(found){
            System.out.println(ch);
        }else{
            System.out.println("Not found");
        }

    }
}
