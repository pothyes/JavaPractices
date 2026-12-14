

public class Expand {
    public static void main(String[] args) {
        String s="b3c4";
        for(int i=0;i<s.length();i+=2){
            char ch=s.charAt(i);
          
                int count=s.charAt(i+1)-'0';

                for(int j=0;j<count;j++){
                    System.out.print(ch);
                
                System.out.println();
            }
        }

    }
}
