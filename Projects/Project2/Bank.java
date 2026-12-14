
class Bank{
    private String BankName;
    String BranchName;
    protected String IfscCode;
    public String Location;

    void input(String BankName,String BranchName,String IfscCode,String Location){
       this.BankName=BankName;
        this.BranchName=BranchName;
        this.IfscCode=IfscCode;
        this.Location=Location;
    }

    void details(){
        System.out.println("=====Bank Details====");
        System.out.println("Bank Name   : "+BankName);
        System.out.println("Branch Name : "+BranchName );
        System.out.println("Ifsc Code   : "+IfscCode);
        System.out.println("Location  : "+Location);
    }

}