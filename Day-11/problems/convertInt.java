public class convertInt {
    public static void main(String[] args) {
        String value="1234";
        int Result=0;

        for(int i=0;i<value.length();i++){
            char ch=value.charAt(i);
            Result=Result*10+(value.charAt(i)-'0');
        }
        System.out.println(Result);
    }
}
