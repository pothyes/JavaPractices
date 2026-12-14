package Inheitence.Multilevel_inheritence;

class mobileBrand{
    void brandName(){
        System.out.println("vivo , oppo , apple -these are indias famous mobile brands");
    }
}
class smartPhone extends mobileBrand{
    void smart(){
        System.out.println("these are smartphpnes");
    }
}
class android extends smartPhone{
    void playStore(){
        System.out.println("All smart phones have a playstore");
    }
}

public class mobilecompany {
    public static void main(String args[]){
        android a=new android();
        a.brandName();a.smart();a.playStore();
    }
}
