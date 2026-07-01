import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {

    //Atm machine code
    Scanner sc = new Scanner(System.in);
    BankAccount obj = new BankAccount(sc);
    boolean isRunning=true;

    
    while (isRunning) {
           
        System.out.println("********************");
        System.out.println("Banking Program");
        System.out.println("********************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("********************");

        System.out.print("Enter your choice(1-4):");
        try{
            int choice=sc.nextInt();

            switch (choice) {
                case 1 -> obj.showBalance();
                case 2 -> obj.deposit();
                case 3 -> obj.withdraw();
                case 4 -> {
                    System.out.println("********************");
                    System.out.println("Exiting....");
                    System.out.println("********************");
                    isRunning = false;
                } 
                default -> System.out.println("Please choose between 1 and 4");
            }
        }
        catch(Exception e){
            System.out.println("Enter numbers only!");
            sc.nextLine();
            continue;
        }
    }
    
    System.out.println("**************************");
    System.out.println("Thankyou! have a nice day!");
    System.out.println("**************************");

    sc.close();
   } 

}
