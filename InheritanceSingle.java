class Employee{
    int id;
    String name;
    String org;



}

class Faculty extends Employee{
    String dept;
    String subject;
    void facultyDetails(){
        System.ot.println("Department is: "+dept+"\nSubject is: "+subject);
    }



}

public class InheritanceSingle {
    public static void main(String[] args){
        Faculty f1=new Faculty();
        
    }

    
}
