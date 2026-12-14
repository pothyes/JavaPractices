class shoping_cart{
    String items;
    int total_count;
    public shoping_cart additem(String itemName,int qty){
        this.items=itemName;
        this.total_count=qty;

        return this;
    }
}


public class shopapp {
    public static void main(String args[]){

        shoping_cart obj=new shoping_cart();
        obj.additem("rice",5);
        String product=obj.items;
        int qty=obj.total_count;
        System.out.println(product);
        System.out.println(qty);
    }
}
