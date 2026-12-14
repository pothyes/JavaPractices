interface Payble{
    void pay(double Amount);
}

class CreditCard implements Payble{
    public void pay(double Amount){
        System.out.println("The amount is creditcard :"+Amount);
    }
}

class cash implements Payble{
    public void pay(double amount){
        System.out.println("the amount is cash :"+amount);
    }
}



public class Credit {
    public static void main(String[] args) {
        Payble p;
        p=new CreditCard();
        p.pay(200.1);
        p=new cash();
        p.pay(100);
        

    }
}
