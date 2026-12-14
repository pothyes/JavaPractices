class example{
    public static void main(String[] args) {
        try{
        int a=10/0;
        }catch(ArithmeticException e){
            System.out.println(e);
            
        }catch(Exception a){
            System.out.println("Invalid Input : "+a);
           
        }
            
        finally{
            System.out.println("Thank yoy");
        }
    }
}