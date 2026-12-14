import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s1="Silent";
        String s2="Listen";

        char ch1[]=s1.toLowerCase().toCharArray();
        char ch2[]=s2.toLowerCase().toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);

        System.out.println(ch1);
        System.out.println(ch2);
        if(Arrays.equals(ch2,ch1)){
            System.out.println("Anagram");
        }
        else{
            System.out.println("Not a anagram");
        }


    }
}
