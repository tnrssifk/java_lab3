
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

public class BankReport {

    // Вывод статистики
    public static void printStatistics(BankService bank) {

        System.out.println("\n===== СТАТИСТИКА БАНКА =====");

        System.out.println("Количество счетов: "
                + bank.getAccountsCount());

        System.out.println("Пополнений: "
                + bank.getDepositsCount());

        System.out.println("Снятий: "
                + bank.getWithdrawalsCount());

        System.out.println("Успешных переводов: "
                + bank.getSuccessfulTransfers());

        System.out.println("Отклонённых переводов: "
                + bank.getFailedTransfers());

        System.out.println("Всего пополнено: "
                + bank.getDepositedTotal() + " руб.");

        System.out.println("Всего снято: "
                + bank.getWithdrawnTotal() + " руб.");

        System.out.println("Общий баланс банка: "
                + bank.getTotalBalance() + " руб.");
    }

    // Вывод итогового отчёта
    public static void save(BankService bank) {

        List<String> report = new ArrayList<>();

        long actualTotal = bank.getTotalBalance();
        long expectedTotal = bank.getExpectedTotalBalance();

        report.add("===== ОТЧЁТ БАНКОВСКОЙ СИСТЕМЫ =====");
        report.add("");

        report.add("Количество счетов: "
                + bank.getAccountsCount());

        report.add("Общая сумма денег: "
                + actualTotal + " руб.");

        report.add("Ожидаемая сумма: "
                + expectedTotal + " руб.");

        report.add("Пополнений: "
                + bank.getDepositsCount());

        report.add("Снятий: "
                + bank.getWithdrawalsCount());

        report.add("Успешных переводов: "
                + bank.getSuccessfulTransfers());

        report.add("Отклонённых переводов: "
                + bank.getFailedTransfers());

        report.add("");

        report.add("Проверка сохранения денег: "
                + (actualTotal == expectedTotal
                ? "УСПЕШНО" : "ОШИБКА"));

        report.add("");
        report.add("===== БАНКОВСКИЕ СЧЕТА =====");

        report.addAll(bank.getAccountsInfo());

        // Сохранение отчёта
        try {

            Files.write(
                    Path.of("bank_report.txt"),
                    report,
                    StandardCharsets.UTF_8
            );

            System.out.println("\nОтчёт сохранён "
                    + "в файл bank_report.txt");

        } catch (IOException e) {

            System.out.println("Ошибка сохранения отчёта: "
                    + e.getMessage());
        }

        // Сохранение истории операций
        try {

            List<String> journal = new ArrayList<>();

            for (BankTransaction transaction : bank.getJournal()) {
                journal.add(transaction.toString());
            }

            Files.write(
                    Path.of("transactions.txt"),
                    journal,
                    StandardCharsets.UTF_8
            );

            System.out.println("История сохранена "
                    + "в файл transactions.txt");

        } catch (IOException e) {

            System.out.println("Ошибка сохранения истории: "
                    + e.getMessage());
        }
    }
}
