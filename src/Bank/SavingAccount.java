package Bank;

public class SavingAccount extends BankAccount {
    private double interestRate;

    public SavingAccount(double balance, double interestRate) {
        super(balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("Начислены проценты: " + interest);
    }

    @Override
    public void printInfo() {
        System.out.println("Накопительный счёт. Баланс: " + getBalance() +
                ", ставка: " + interestRate + "%");
    }
}