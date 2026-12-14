interface swimable{
    void swim();
}
interface walkable{
    void walk();
}

class duck implements swimable,walkable{
    public void swim(){
        System.out.println("Duck can swim");
    }
    public void walk(){
        System.out.println("duck can walk");
    }
}


public class multpleinherit {
    public static void main(String[] args) {
        swimable s=new duck();
        s.swim();//s.walk();
    }
}
