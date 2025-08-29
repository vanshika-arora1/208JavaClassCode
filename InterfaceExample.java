interface Institute{
    abstract void Register();
    abstract void Infrastructure();
    abstract void Students();
    abstract void Staff();
    static void staticConcrete(){
        System.out.println("Static Concrete method inside interface");
    }
    default void defConcrete(){
        privateConcrete();
        System.out.println("Default Concrete method inside interface");
    }
    private void privateConcrete(){
        System.out.println("Private method inside interface");
    }
}

    class ABES implements Institute{
        public void Register(){
            System.out.println("Kiet is registered with AKTU.");
        }
        public void Infrastructure(){
            System.out.println("Kiet has digital classrooms.");
        }
        public void Students(){
            System.out.println("    Admissions through counselling");
        }
        public void Staff(){
            System.out.println("Kiet has well trained staff.");
        }
        void medicalFacility(){
            System.out.println("Kiet has its own hospital inside campus.")
        }
    }





public class InterfaceExample {
    public static void main(String[] args){
        Institute ii;
        ii=new ABES();
        ii.Register();
        ii.Infrastructure();
        ii.Students();
        ii.Staff();
        Institute.staticConcrete();
        ii.defConcrete();


    }
}
