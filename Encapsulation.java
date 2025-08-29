import java.util.Scanner;
class EmployeeEncap{
    private int Account_balance;
    private int upi_pin=9998899;

    public void setBalance(int balance){
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter UPI Pin");
        int pin=sc.nextInt();
        if(pin==upi_pin){
            Account_balance=balance;
            System.out.println("Congratulations Salary is credited");

        }
        else{
            System.out.println("Salary not credited");
        }
    }

    public int getBalance(){
        Scanner sc=new Scanner(System.in);
        System.out.println("To know the balance please enter upi pin");
        int pin=sc.nextInt();
        if(pin==upi_pin){
        System.out.println("Available balance is: "+Account_balance);
        return Account_balance;
        }
        else{
            System.out.println("!!Wrong Pin!! Unable to fetch balance");
        }
    return -1;
    }
}

public class Encapsulation {
    public static void main(String[] args){
        EmployeeEncap ee=new EmployeeEncap();
        ee.setBalance(90000);

        ee.getBalance();
    }
    
}
