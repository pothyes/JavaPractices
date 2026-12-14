
package tasks;
import java.util.*;

import java.util.Scanner;

class animal{
    void sound(){
        System.out.println("All animals make sound");
    }
}
class dog extends animal{
    void sound(){
        System.out.println("Dog makes Bark...");
    }
}
class Cat extends animal{
    void sound(){
        System.out.println("cat makes meow...");
    }
}

class cow extends animal{
    void sound(){
        System.out.println("cow makes ma ma...");
    }
}

public class Animals {
    public static void main(String[] args) {
        animal a;
        Scanner scan=new Scanner(System.in);
        System.out.println("ENter a your animal 1.dog 2.cat 3.cow");
        String s=scan.nextLine();
        s.equalsIgnoreCase(s);
        if(s.equals("dog")){
            a=new dog();
            a.sound();
        }
        else if(s.equals("cat")){
            a=new Cat();
            a.sound();
        }
        else if(s.equals("cow")){
            a=new cow();
                a.sound();
            
        }
        else{
            System.out.println("You enter a wrong animal");
        }


    }
}
