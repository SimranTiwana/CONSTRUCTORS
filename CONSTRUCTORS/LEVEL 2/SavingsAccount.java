import java.util.Scanner;

class BankAccount {
    Scanner input = new Scanner(System.in);
    public String accountNumber;
    protected String accountHolder;
    private double balance;

    BankAccount() {
        System.out.println("\nEnter account details:");
        System.out.print("Account Number: ");
        accountNumber = input.next();
        System.out.print("Account Holder: ");
        accountHolder = input.next();
        System.out.print("Initial Balance: ");
        balance = input.nextDouble();
    }

    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amt = input.nextDouble();
        balance += amt;
        System.out.println("Updated Balance: " + balance);
    }

    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amt = input.nextDouble();
        if (amt <= balance) {
            balance -= amt;
            System.out.println("Updated Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void displayAccount() {
        System.out.println("\nAccount Number: " + accountNumber + ", Account Holder: " + accountHolder + ", Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    String interestType;

    SavingsAccount() {
        System.out.print("Interest Type (Simple/Compound): ");
        interestType = input.next();
    }

    public void displaySavings() {
        System.out.println("\nSavings Account Details:");
        System.out.println("Account Number: " + accountNumber + ", Account Holder: " + accountHolder + ", Interest Type: " + interestType);
        showBalance();
    }

    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount();
        sa.displayAccount();
        sa.deposit();
        sa.withdraw();
        sa.displaySavings();
    }
}
