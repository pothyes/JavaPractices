import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionMethods {
    public static void main(String[] args) {
        List<Integer> num=new ArrayList<>();
        num.add(10);
        num.add(1);
        num.add(23);
        num.add(11);
        num.add(20);
        num.add(1);

        System.out.println(num);
        Collections.sort(num);
        System.out.println("Sort : "+num);

        Collections.reverse(num);
        System.out.println("Reverce : "+num);

        Collections.shuffle(num);
        System.out.println("Shuffle : "+num);

        Collections.swap(num,0,4);
        System.out.println("Swap : "+num);

        System.out.println("Max : "+Collections.max(num));
        System.out.println("Min : "+Collections.min(num));
        System.out.println("Frequency : "+Collections.frequency(num,1));
        Collections.sort(num);
        System.out.println("Binary Search : "+Collections.binarySearch(num,23));

        ArrayList<Integer> num1=new ArrayList<>();
        num1.addAll(num);
        System.out.println(Collections.disjoint(num1,num1));


    }
}
