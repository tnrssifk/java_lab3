
import java.util.concurrent.ThreadLocalRandom;

public class TransferWorker implements Runnable {

    private BankService bank;
    private int accountCount;
    private int operationsCount;

    private volatile int completedOperations = 0;

    public TransferWorker(BankService bank, int accountCount,
                          int operationsCount) {

        this.bank = bank;
        this.accountCount = accountCount;
        this.operationsCount = operationsCount;
    }

    @Override
    public void run() {

        ThreadLocalRandom random =
                ThreadLocalRandom.current();

        for (int i = 0; i < operationsCount; i++) {

            int fromId = random.nextInt(1, accountCount + 1);

            int toId;

            do {
                toId = random.nextInt(1, accountCount + 1);
            } while (fromId == toId);

            long amount = random.nextLong(1, 501);

            bank.transfer(fromId, toId, amount);

            completedOperations++;
        }
    }

    public int getCompletedOperations() {
        return completedOperations;
    }
}
