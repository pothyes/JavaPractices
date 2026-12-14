class animal{
    void eat(){
        System.out.println("Animals eat");
    }
}
class dog extends animal{
    void bark(){
        System.out.println("dogs are bark");
    }
}

public class main {
    public static void main(String[] args) {
            dog d=new dog();
            d.bark();
            d.eat();
    }
}
