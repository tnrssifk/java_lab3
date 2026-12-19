
import java.util.ArrayList;
import java.util.List;

public class BankService {

    private ArrayList<BankAccount> accounts;
    private ArrayList<BankTransaction> journal;

    private int successfulTransfers = 0;
    private int failedTransfers = 0;

    private int depositsCount = 0;
    private int withdrawalsCount = 0;

    private long initialFunds = 0;
    private long depositedTotal = 0;
    private long withdrawnTotal = 0;

    // Создание банка и начальных счетов
    public BankService(int accountCount, long initialBalance) {

        accounts = new ArrayList<>();
        journal = new ArrayList<>();

        for (int i = 1; i <= accountCount; i++) {

            accounts.add(new BankAccount(i, initialBalance));
            initialFunds += initialBalance;
        }
    }

    // Создание нового счёта
    public synchronized boolean createAccount(long initialBalance) {

        if (initialBalance < 0) {
            return false;
        }

        int newId = accounts.size() + 1;

        accounts.add(new BankAccount(newId, initialBalance));

        initialFunds += initialBalance;

        journal.add(new BankTransaction(
                "Создание счёта", 0, newId, initialBalance));

        return true;
    }

    // Пополнение счёта
    public synchronized boolean deposit(int accountId, long amount) {

        if (accountId < 1 || accountId > accounts.size()
                || amount <= 0) {
            return false;
        }

        BankAccount account = accounts.get(accountId - 1);

        account.deposit(amount);

        depositedTotal += amount;
        depositsCount++;

        journal.add(new BankTransaction(
                "Пополнение", 0, accountId, amount));

        return true;
    }

    // Снятие денег
    public synchronized boolean withdraw(int accountId, long amount) {

        if (accountId < 1 || accountId > accounts.size()
                || amount <= 0) {
            return false;
        }

        BankAccount account = accounts.get(accountId - 1);

        if (!account.withdraw(amount)) {
            return false;
        }

        withdrawnTotal += amount;
        withdrawalsCount++;

        journal.add(new BankTransaction(
                "Снятие", accountId, 0, amount));

        return true;
    }

    // Перевод между счетами
    public synchronized boolean transfer(
            int fromId, int toId, long amount) {

        if (fromId < 1 || fromId > accounts.size()
                || toId < 1 || toId > accounts.size()
                || fromId == toId || amount <= 0) {

            failedTransfers++;

            journal.add(new BankTransaction(
                    "Отклонённый перевод", fromId, toId, amount));

            return false;
        }

        BankAccount from = accounts.get(fromId - 1);
        BankAccount to = accounts.get(toId - 1);

        if (!from.withdraw(amount)) {

            failedTransfers++;

            journal.add(new BankTransaction(
                    "Отклонённый перевод", fromId, toId, amount));

            return false;
        }

        to.deposit(amount);

        successfulTransfers++;

        journal.add(new BankTransaction(
                "Перевод", fromId, toId, amount));

        return true;
    }

    // Получение общей суммы денег
    public synchronized long getTotalBalance() {

        long total = 0;

        for (BankAccount account : accounts) {
            total += account.getBalance();
        }

        return total;
    }

    // Ожидаемая сумма с учётом пополнений и снятий
    public synchronized long getExpectedTotalBalance() {

        return initialFunds + depositedTotal - withdrawnTotal;
    }

    // Количество счетов
    public synchronized int getAccountsCount() {
        return accounts.size();
    }

    // Получение информации о счетах
    public synchronized List<String> getAccountsInfo() {

        List<String> result = new ArrayList<>();

        for (BankAccount account : accounts) {

            result.add("Счёт " + account.getId()
                    + ": " + account.getBalance() + " руб.");
        }

        return result;
    }

    // Получение журнала
    public synchronized List<BankTransaction> getJournal() {
        return new ArrayList<>(journal);
    }

    public synchronized int getSuccessfulTransfers() {
        return successfulTransfers;
    }

    public synchronized int getFailedTransfers() {
        return failedTransfers;
    }

    public synchronized int getDepositsCount() {
        return depositsCount;
    }

    public synchronized int getWithdrawalsCount() {
        return withdrawalsCount;
    }

    public synchronized long getDepositedTotal() {
        return depositedTotal;
    }

    public synchronized long getWithdrawnTotal() {
        return withdrawnTotal;
    }

    // Вывод счетов
    public synchronized void printAccounts() {

        for (BankAccount account : accounts) {

            System.out.println("Счёт " + account.getId()
                    + ": " + account.getBalance() + " руб.");
        }
    }
}
