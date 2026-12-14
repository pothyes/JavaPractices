public class Expand1 {
    public static void main(String[] args) {
        String s="3a1b2c4d2e";

        for(int i=0;i<s.length();i+=2){
            int count=s.charAt(i)-'0';
            char ch=s.charAt(i+1);

            for(int j=0;j<count;j++){
                System.out.print(ch); P"
            }
            System.out.println();
        }
    }
}
