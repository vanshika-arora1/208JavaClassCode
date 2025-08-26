package Kiet;

public class EmployeeKiet {
    public String Emp_name;
    private int Salary;
    protected int Emp_id;
    String organisation;

    void EmployeeDetails(){
        System.out.println("Details of Kiet Employees are:"+"\n"+Emp_id+" "+Emp_name+" "+organisation+" "+Salary);
    }

    public static void main(String[] args){
        EmployeeKiet ek=new EmployeeKiet();
        ek.Emp_name="Divya";
        ek.Emp_id=1;
        ek.Salary=200000;
        ek.organisation="Kiet";




    }

    
}
