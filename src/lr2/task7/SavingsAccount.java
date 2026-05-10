package lr2.task7;

public class SavingsAccount implements BankAccount {

    private String ownerName;
    private double balance;

    public SavingsAccount(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        this.balance = initialBalance;
        System.out.println("Открыт счёт для: " + ownerName + ", начальный баланс: " + initialBalance + " руб.");
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Пополнение на " + amount + " руб. Баланс: " + balance + " руб.");
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Снятие " + amount + " руб. Баланс: " + balance + " руб.");
    }

    @Override
    public double getBalance() {
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }
}