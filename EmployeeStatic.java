public class EmployeeStatic {
    int EMP_ID;
    String Org;
    void details(){
        System.out.println("ID:"+EMP_ID+" "+"Organisation is:"+Org);
    }

    public static void main(String[] args){

        EmployeeStatic.Org="Kiet";
        EmployeeStatic es=new EmployeeStatic();
        es.EMP_ID=101;
        es.details();

        EmployeeStatic es2=new EmployeeStatic();
        es2.EMP_ID=102;
        es2.details();

    }
    
}
