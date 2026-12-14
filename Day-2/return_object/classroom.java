class Light_bulb{
    String state;
    public Light_bulb toggle(String status){
        this.state=status;
        return this;
    }
}


public class classroom {
    public static void main (String args[]){
        Light_bulb obj=new Light_bulb();
         Light_bulb newState= obj.toggle("on");
         System.out.println(newState.state);
      

    }
}
