class Animal{
    void eat(){
        System.out.println("All animals are eat");
    }
}
class dog extends Animal{
    void bark(){
        System.out.println("Dogs are bark");
    }
}  
class bird extends dog{ 
    void fly(){
        System.out.println("All birds are fly");
    }
}



public class zoo{
    public static void main(String args[]){
        bird obj=new bird();
        obj.eat();
        obj.bark();
        obj.fly();
    }
}