
class animal{
    void sound(){
        System.out.println("animal make sound");
    }
}
class dog extends animal{
    void sound(){
        System.out.println("dag bark");
    }
}
class cat extends animal{
    void sound(){
        System.out.println("cat meow");
    }
}
class lion extends animal{
    void sound(){
        System.out.println("lion roar");
    }
}


public class animals {
    public static void main(String[] args) {
        animal a=new dog();
        a.sound();
        animal c=new cat();
        c.sound();
    }
}
