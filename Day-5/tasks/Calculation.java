package tasks;

import java.util.Scanner;

class Addition{
    double add(int a,int b){
        return a+b;
    }
    double add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
}


public class Calculation {
    public static void main(String[] args) {
        Addition a=new Addition();
        System.out.println (a.add(1,2,3));
        System.out.println( a.add(1,2, 0));
        System.out.println(a.add(1.3,1.6));

    }
}
