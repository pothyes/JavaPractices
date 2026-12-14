class Example{
    public static void main(String[] args) {
        int Availble=5000;
        int withdraw=7500;

        try{
            if(Availble<withdraw){
                throw new ArithmeticException("Insufficient balance");
            }
            else{
                System.out.println("Amount Withdraw Success fully");
            }
        }catch(ArithmeticException e){
            System.out.println(e);
        }
    }
}