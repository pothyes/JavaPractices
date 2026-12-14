class info{


public String name="pothyes"; 
 
}

class display extends info{
    void display(){

        System.out.println(name);
    }
}


public class student {
    public static void main(String[] args) {
        display d=new display(); 

        d.display();
    }
}
