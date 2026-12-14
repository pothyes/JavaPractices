import java.util.Scanner;

public class Employee {
    private String Name;
    private Integer Age;
    private String Department;
    private int Salary;
    Scanner scan=new Scanner(System.in);

    Employee(String Name,Integer Age,String Department,int Salary){

        this.Name = Name;
        this.Age = Age;
        this.Department = Department;
        this.Salary = Salary;
    }



    public void setName(String name) {
        this.Name=Name;
    }public String getName() {return Name;}

    public void setAge(Integer age) {
        if (Age > 0) {
            this.Age = Age;
        }
        else{
            System.out.println("Enter a ValiD Age");
        }
    }public Integer getAge() {return Age;}

    public void setDepartment(String department) {
        this.Department = department;
    }public String getDepartment() {return Department;}

    public void setSalary(Double salary) {
        if(Salary>0){
            this.Salary=Salary;
        }else{
            System.out.println("Enter a Valid Salary");
        }
    }

    public int getSalary() {return Salary;}

    @Override
    public String toString() {
        return
                " Name : "+Name+ "\n"+
                " Age : "+Age+ "\n"+
                " Department: "+Department+ "\n"+
                " Salary : "+Salary ;

    }
}


