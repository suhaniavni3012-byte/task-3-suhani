import java.util.InputMismatchException;
import java.util.Scanner;

public class BankAccount {

    private double balance = 0.0;

    //Scanner sc = new Scanner(System.in);
    private Scanner sc;

    public BankAccount(Scanner sc){
        this.sc=sc;
    }

    public void showBalance(){
        System.out.println("********************");
        System.out.printf("Current Balance: Rs. %.2f\n",balance);
        System.out.println("********************");
        System.out.println();
    }

    public void deposit(){
        
        try{
            System.out.print("Enter amount to be deposited:");
            double amount=sc.nextDouble();

            if(amount <= 0){
                System.out.println("Amount must be greater than 0!");
                return;
            }
            balance += amount;
            System.out.printf("Rs. %.2f deposited successfully\n",amount);
            System.out.println("********************");
            System.out.println();
        }

        catch(InputMismatchException e){
            System.out.println("Please enter numbers only!");
            sc.nextLine();
        }

    }
    
    public void withdraw(){
        
        try{
            System.out.print("Enter amount to be withdrawn:");
            double amount=sc.nextDouble();

            if(amount <= 0){
                System.out.println("Invalid Amount!");
                return;
            }
            if(amount > balance){
                System.out.println("INSUFFICIENT BALANCE!");
                return;
            }
            balance -= amount;
            System.out.printf("Rs. %.2f withdrawn successfully\n",amount);
            System.out.println("********************");
            System.out.println();
        }
        catch(InputMismatchException e){
            System.out.println("Please enter numbers only!");
            sc.nextLine();
        }
        
    }
}
