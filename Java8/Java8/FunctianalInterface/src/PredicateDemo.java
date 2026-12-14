import java.util.ArrayList;
import java.util.function.Predicate;

public class PredicateDemo{
    public static void main(String[] args) {
        Predicate<Integer> p;
        p=(n)->n%2==0?true:false;
        if(p.test(10)){
            System.out.println("Even");
        }
        else{
            System.out.println("Not Even");
        }

        p=(n)->n<0;
        if(p.test(-4)){
            System.out.println("Negative ");
        }
        else{
            System.out.println("Positive");
        }

        Predicate<Integer> p1=(n)->n<=50;
        if(p1.test(29)){
            System.out.println("Less than 50");
        }
        else{
            System.out.println("Greater than 50");
        }
    }
}


class predicateChain{
    public static void main(String[] args) {
        Predicate<Integer> Even=(a )->a%2==0;
        Predicate<Integer> Greater=(b)->b>20;

        Predicate<Integer> Result=Even.and(Greater);
        System.out.println(Result.test(55));

        Predicate<Integer>Result1=Even.or(Greater);
        System.out.println(Result1.test(20));
        System.out.println(Result1.test(55));

        Predicate<Integer>ResultNeaget=Even.negate();
        System.out.println(ResultNeaget.test(90));

        ArrayList<Integer> a=new ArrayList<>();
        a.add(20);
        a.add(30);
        a.add(79);
        a.add(12);

        System.out.println("------------------");
        for(Integer temp:a){
            Predicate<Integer> Even1 = (b) -> temp%2==0;
            Predicate<Integer> Greater1=(b)-> temp>50;
            Predicate<Integer> Result2= Even1.and(Greater1);
            if(Result2.test(temp)){
                System.out.println("EVEN And Grater: " + temp);
            }

        }

    }
}