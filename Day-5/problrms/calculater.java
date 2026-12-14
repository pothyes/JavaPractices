

class calculater{
    void add(int a,int b){
        System.out.println(a+b);
    }
    void add(double a,double b){
        System.out.println(a+b);
    }
    void add(String a,String b){
        System.out.println(a+b);
    }
    public static void main(String args[]){
       calculater c=new calculater();
       c.add("hi","everyone");c.add(1,2);c.add(10.9,12.9);
}
}