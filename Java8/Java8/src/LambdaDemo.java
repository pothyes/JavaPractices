import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;

interface Even{
    void EvenMethod(int a);
}

public class LambdaDemo {
    public static void main(String[] args) {

        Even e=(int a)-> {
            if (a%2==0){
                System.out.println("Even");
            }
            else{
                System.out.println("Not Even");
            }
        };
        e.EvenMethod(27);
        e.EvenMethod(20);

    }
}

interface Maximum{
    void CheckMaximum(int a,int b);
}
class MaximumDeno{
    public static void main(String[] args) {
        Maximum m=(a,b)->{
            if(a<b){
                System.out.println("B is big Number");
            }
            else{
                System.out.println("A is Big Number");
            }
        };
        m.CheckMaximum(13,38);
        m.CheckMaximum(1,-3);
    }
}


interface Leangt{
    void Length(String s);
}
class UpperDemo{
    public static void main(String[] args) {
        Leangt l=(s)-> System.out.println(s.length());
        l.Length("Hi");
        l.Length("Poyhyes");
    }
}

interface Square{
    int SquareNumber(int a);
}

class calculateDemo{
    public static void main(String[] args) {
        Square s=(int a)-> a*a;

        System.out.println(s.SquareNumber(20));
        System.out.println(s.SquareNumber(11));
    }
}

interface Addition{
    void add(int a,int b);
}

class CalculaterDemo{
    public static void main(String[] args) {
        Addition a=(int x,int y)-> System.out.println( x+y);
        a.add(10,26);
        a.add(76,67);
    }
}

interface UpperDemo2{
    String Calculate(String a);
}
class UpperDemo3{
    public static void main(String[] args) {
        UpperDemo2 u=(String a)->a.toUpperCase();
        System.out.println(u.Calculate("aakash"));
        System.out.println(u.Calculate("Raja"));
    }
}

interface sum{
    void Calculation(int n);
}
class Positive{
    public static void main(String[] args) {
        sum s=(int a)->{
           if(a>0){
               System.out.println("Positive");
           } else if (a<0) {
               System.out.println("Negative");
           }else {
               System.out.println("Zero");
           }
        };
        s.Calculation(20);
        s.Calculation(0);
        s.Calculation(-11);
    }
}

interface MultipleParameter{
    String Calculation(int a,int b);
}
interface  Large{
    int Calculation(int a,int b);
}
class BigDemo{
    public static void main(String[] args) {
        MultipleParameter m=(int a,int b)-> a>b? "a is Big":"b is big";
        System.out.println(m.Calculation(20,11));
        System.out.println(m.Calculation(11,1));

        Large l=(int a,int b)->a>b?a:b;
        System.out.println(l.Calculation(20,30));
        System.out.println(l.Calculation(20,1));
    }
}

class ArrayListLambdaDemo{
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(11);
        a.add(30);
        a.forEach(n -> {
            System.out.println(n);
        });

        a.forEach(n -> {
            if (n % 2 == 0) {
                System.out.println("Even");
            } else {
                System.out.println("ODD");
            }
        });

        a.forEach(n -> {
            System.out.println(n % 2 == 0 ? "Even" : "Odd");
        });

         a.removeIf(number->number%2!=0);

        System.out.println(a);
    }
}

class ArrayListLamdademo{
    public static void main(String[] args) {
        ArrayList<String> a=new ArrayList<>();

        a.add("Pothyes");
        a.add("Aakash");
        a.add("Manikandan");
        a.add("Raja");

        a.sort((s,b)->s.compareTo(b));
        System.out.println(a);

        a.sort((s,b)->s.length()-b.length());
        System.out.println(a);

        a.sort((m,n)->n.length()-m.length());
        System.out.println(a);
    }
}
