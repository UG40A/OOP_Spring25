import java.util.Scanner;

public class Savings {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
        System.out.print("Enter your initial balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter the annual interest rate: ");
        double interestRate = sc.nextDouble();
        double interestAmount = balance * (interestRate / 100);
        double newBalance = balance + interestAmount;

        System.out.println("Initial Balance: $" + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("New Balance: $" + newBalance);
    }
}
