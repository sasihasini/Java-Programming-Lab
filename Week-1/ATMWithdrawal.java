import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance, amount;

        System.out.print("Enter balance: ");
        balance = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        amount = sc.nextDouble();

        if (amount > 0 && amount % 100 == 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Invalid Withdrawal");
        }

        sc.close();
    }
}
