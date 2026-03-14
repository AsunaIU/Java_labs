package lr2.task7;

public class Main {
    public static void main(String[] args) {

        BankAccount account = new SavingsAccount("Петр Ильич", 1000.0);

        System.out.println("Текущий баланс: " + account.getBalance() + " руб.\n");

        account.deposit(500.0);
        account.withdraw(200.0);
        account.withdraw(2000.0);

        System.out.println("\nИтоговый баланс: " + account.getBalance() + " руб.");
    }
}