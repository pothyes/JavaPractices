interface operation1{
    void AddOperation(int a,int b);
}
interface  operation2{
    void subOperation(int a,int b);
}

interface operation3{
    int multipleOperation(int a,int b);
}

public class ThreeOperation {
    public static void main(String[] args) {

        operation1 o=(a,b)-> System.out.println(a+b);
        o.AddOperation(10,15);

        operation2 o2=(a,b)-> System.out.println(a-b);
        o2.subOperation(10,15);

        operation3 o3=(a,b)->a*b;
        System.out.println(o3.multipleOperation(10,15));


    }
}
@FunctionalInterface
interface calculater {

    public int calculation(int a,int b);
        }
class singleOperation{
    public static void main(String[] args) {

        calculater operation;
        operation=(a,b)-> {
            return a + b;
        };
        System.out.println("Addition : "+operation.calculation(10,15));

        operation=(a,b)-> {
            return a * b;
        };
        System.out.println("Multiplication : "+operation.calculation(10,15));

         operation=(a,b)-> {
            return a - b;
        };
        System.out.println("Substreaction : "+operation.calculation(10,15));
    }
}
