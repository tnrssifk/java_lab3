
public class BankAccount {

    private final int id;
    private long balance;

    public BankAccount(int id, long balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public long getBalance() {
        return balance;
    }

    // Пополнение счёта
    void deposit(long amount) {
        balance += amount;
    }

    // Снятие денег
    boolean withdraw(long amount) {

        if (amount <= 0 || balance < amount) {
            return false;
        }

        balance -= amount;
        return true;
    }
}
