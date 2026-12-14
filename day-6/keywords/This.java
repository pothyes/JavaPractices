class parent{
    parent(int a,int b,int c){
        this(a,b);
        System.out.println(a+b+c);
        System.out.println("three argument constructor is called");
    }
    parent(int a,int b){
        this(a);
        System.out.println(a+b);
        System.out.println("two argumen called");
    }
    parent(int a){
        System.out.println(a);
        System.out.println("one argument is called");
    }
}



public class This{
    public static void main(String args[]){
        parent p=new parent(1,2,3);
    }
}