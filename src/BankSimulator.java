
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BankSimulator {

    public static boolean runSimulation(
            BankService bank,
            int threadCount,
            int transferCount) {

        if (threadCount < 1 || transferCount < 1
                || bank.getAccountsCount() < 2) {

            System.out.println("Неверные параметры симуляции.");
            return false;
        }

        System.out.println("\n===== ЗАПУСК СИМУЛЯЦИИ =====");

        System.out.println("Количество потоков: " + threadCount);
        System.out.println("Количество переводов: " + transferCount);

        ExecutorService executor =
                Executors.newFixedThreadPool(threadCount);

        ArrayList<TransferWorker> workers = new ArrayList<>();

        int operationsPerThread = transferCount / threadCount;
        int remainder = transferCount % threadCount;

        // Создание и запуск потоков
        for (int i = 0; i < threadCount; i++) {

            int operations = operationsPerThread
                    + (i < remainder ? 1 : 0);

            TransferWorker worker = new TransferWorker(
                    bank, bank.getAccountsCount(), operations);

            workers.add(worker);

            executor.submit(worker);
        }

        executor.shutdown();

        try {

            if (!executor.awaitTermination(
                    1, TimeUnit.HOURS)) {

                executor.shutdownNow();

                System.out.println("Симуляция не завершилась вовремя.");
                return false;
            }

        } catch (InterruptedException e) {

            executor.shutdownNow();
            Thread.currentThread().interrupt();

            System.out.println("Симуляция была прервана.");
            return false;
        }

        // Результаты работы каждого потока
        System.out.println("\nРезультаты работы потоков:");

        for (int i = 0; i < workers.size(); i++) {

            System.out.println("Поток " + (i + 1)
                    + ": завершено "
                    + workers.get(i).getCompletedOperations()
                    + " операций");
        }

        System.out.println("\nСимуляция успешно завершена!");

        return true;
    }
}

