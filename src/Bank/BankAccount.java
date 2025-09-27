package Bank;

public class BankAccount implements Printable {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Пополнение на " + amount + ". Баланс: " + balance);
        } else {
            System.out.println("Ошибка: сумма должна быть положительной.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Снятие " + amount + ". Баланс: " + balance);
        } else {
            System.out.println("Ошибка: недостаточно средств или неверная сумма.");
        }
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public void printInfo() {
        System.out.println("Обычный счёт. Баланс: " + balance);
    }
}