interface shape2DInterface{
    void calculateArea();
}

class circle implements shape2DInterface{
    public void calculateArea(){
        int radius=5;
        double size=3.14*radius*radius;
        System.out.println("the circle size : "+ size);
    }
}
class square implements shape2DInterface{
    public void calculateArea(){
        int l=10;
        int b=15;
        double size=l*b;
        System.out.println("the square size : "+size);
    }
}



public class Shape {
    public static void main(String[] args) {
        shape2DInterface s;
        s=new circle();s.calculateArea();
        s=new square();s.calculateArea();
    }
}
