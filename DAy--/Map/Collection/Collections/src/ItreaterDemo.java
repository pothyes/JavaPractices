import jdk.dynalink.linker.LinkerServices;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

public class ItreaterDemo {
    public static void main(String[] args) {
        ArrayList<String> s=new ArrayList<>();
        s.add("Pothyes");
        s.add("Ramu");
        s.add("Aakash");
        s.add("Arjun");

        Iterator<String> it=s.iterator();


        while (it.hasNext()){
            String product=it.next();
            System.out.println(product);
        }
    }
}

class ItreatorDemo1{
    public static void main(String[] args) {
        ArrayList<String> animal=new ArrayList<>();
        animal.add("Lion");
        animal.add("Chettah");
        animal.add("Tiger");
        animal.add("Cat");

        Iterator<String> it=animal.iterator();

        while (it.hasNext()){
            String Animals=it.next();
            System.out.println(Animals);
        }
    }
}

class ItreaterDemo3{
    public static void main(String[] args) {
        ArrayList<Integer> num=new ArrayList<>();
        num.add(10);
        num.add(28);
        num.add(1);
        num.add(11);
        num.add(17);

        Iterator<Integer> it=num.iterator();

        while (it.hasNext()){
            int Numbers=it.next();

            if(Numbers%2!=0){
                it.remove();
                System.out.println(Numbers);
            }

        }
    }
}

class ItreatorDemo4{
    public static void main(String[] args) {
        ArrayList<Integer> num=new ArrayList<>();
        num.add(20);
        num.add(28);
        num.add(75);
        num.add(80);
        num.add(10);

        Iterator<Integer> it=num.iterator();

        while (it.hasNext()){
            int numbers=it.next();

            if(numbers%10==0){
                it.remove();
            }

        }
        System.out.println(num);
    }
}



