import java.util.Scanner;

abstract class BankAccount {

    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;
    protected String accountType;

    public BankAccount(String accountNumber, String accountHolderName,
                       double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

    public void displayAccountDetails() {
        System.out.println("Account Details:");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Type: " + accountType);
        System.out.printf("Balance: $%.1f\n", balance);
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(String accNo, String name, double bal, String type) {
        super(accNo, name, bal, type);
    }

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Invalid Transaction");
        } else {
            balance += amount;
            System.out.printf("Deposit Successful. Updated Balance: $%.1f\n", balance);
        }
    }

    public void withdraw(double amount) {
        if (amount < 0 || balance < amount) {
            System.out.println("Invalid Transaction");
        } else {
            balance -= amount;
            System.out.printf("Withdrawal Successful. Updated Balance: $%.1f\n", balance);
        }
    }
}

class CurrentAccount extends BankAccount {

    public CurrentAccount(String accNo, String name, double bal, String type) {
        super(accNo, name, bal, type);
    }

    @Override
    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Invalid Transaction");
        } else {
            balance += amount;
            System.out.printf("Deposit Successful. Updated Balance: $%.1f\n", balance);
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount < 0 || balance < amount) {
            System.out.println("Invalid Transaction");
        } else {
            balance -= amount;
            System.out.printf("Withdrawal Successful. Updated Balance: $%.1f\n", balance);
        }
    }
}

public class BankManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the account number:");
        String accNo = sc.nextLine();

        System.out.println("Enter the account holder's name:");
        String name = sc.nextLine();

        System.out.println("Enter the initial balance:");
        double balance = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter the account type:");
        String type = sc.nextLine();

        BankAccount account;

        if (type.equalsIgnoreCase("Savings")) {
            account = new SavingsAccount(accNo, name, balance, type);
        } else {
            account = new CurrentAccount(accNo, name, balance, type);
        }

        account.displayAccountDetails();

        System.out.println("Enter deposit amount:");
        double dep = sc.nextDouble();
        account.deposit(dep);

        System.out.println("Enter withdrawal amount:");
        double with = sc.nextDouble();
        account.withdraw(with);

        account.displayAccountDetails();
        sc.close();
    }
}
