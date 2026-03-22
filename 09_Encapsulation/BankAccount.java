import java.util.Scanner;
abstract class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;
    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getHolderName() {
        return holderName;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance!");
        }
    }
    public abstract void calculateInterest();
}
class SavingsAccount extends BankAccount {
    private double interestRate = 0.04; 

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }
    @Override
    public void calculateInterest() {
        double interest = getBalance() * interestRate;
        System.out.println("Savings Account Interest: " + interest);
    }
}
class CurrentAccount extends BankAccount {
    private double interestRate = 0.02; 
    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }
    @Override
    public void calculateInterest() {
        double interest = getBalance() * interestRate;
        System.out.println("Current Account Interest: " + interest);
    }
}
interface Loanable {
    void applyForLoan(double amount);
    boolean calculateLoanEligibility();
}
class LoanableSavingsAccount extends SavingsAccount implements Loanable {
    public LoanableSavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }
    @Override
    public void applyForLoan(double amount) {
        if (calculateLoanEligibility()) {
            System.out.println("Loan of " + amount + " approved for " + getHolderName());
        } else {
            System.out.println("Loan request denied for " + getHolderName());
        }
    }
    @Override
    public boolean calculateLoanEligibility() {
        return getBalance() >= 5000;
    }
}
public class BankingSystemDemo {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount("SA123", "Kritika", 10000);
        BankAccount acc2 = new CurrentAccount("CA456", "Rahul", 20000);
        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.calculateInterest();
        acc2.deposit(5000);
        acc2.withdraw(3000);
        acc2.calculateInterest();
        LoanableSavingsAccount loanAcc = new LoanableSavingsAccount("LS789", "Kritika", 8000);
        loanAcc.applyForLoan(20000);
    }
}