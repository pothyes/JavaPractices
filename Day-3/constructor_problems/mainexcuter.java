class datacounter{
    int count;
    public  datacounter increment(int value){
        this.count=value;
        return this;
    }
}



public class mainexcuter {
    public static void main(String args[]){
        datacounter objmain=new datacounter();
        datacounter a=objmain.increment(90);
        System.out.println(a.count);

    }
}
