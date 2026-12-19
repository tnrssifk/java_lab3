
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== БАНКОВСКАЯ СИСТЕМА =====");

        int accountCount = readInt(
                scanner, "Начальное количество счетов: ", 2);

        long initialBalance = readLong(
                scanner, "Начальный баланс каждого счёта: ", 0);

        BankService bank =
                new BankService(accountCount, initialBalance);

        boolean running = true;

        while (running) {

            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("1. Создать банковский счёт");
            System.out.println("2. Показать все счета");
            System.out.println("3. Пополнить счёт");
            System.out.println("4. Снять деньги");
            System.out.println("5. Перевести деньги");
            System.out.println("6. Посмотреть историю операций");
            System.out.println("7. Запустить многопоточную симуляцию");
            System.out.println("8. Посмотреть статистику банка");
            System.out.println("9. Сохранить отчёт");
            System.out.println("0. Выход");

            int choice = readInt(scanner, "Ваш выбор: ", 0);

            switch (choice) {

                case 1:
                    createAccount(scanner, bank);
                    break;

                case 2:
                    bank.printAccounts();
                    break;

                case 3:
                    depositMoney(scanner, bank);
                    break;

                case 4:
                    withdrawMoney(scanner, bank);
                    break;

                case 5:
                    transferMoney(scanner, bank);
                    break;

                case 6:
                    showHistory(bank);
                    break;

                case 7:
                    runSimulation(scanner, bank);
                    break;

                case 8:
                    BankReport.printStatistics(bank);
                    break;

                case 9:
                    BankReport.save(bank);
                    break;

                case 0:
                    BankReport.save(bank);
                    running = false;
                    System.out.println("\nРабота программы завершена.");
                    break;

                default:
                    System.out.println("Такого пункта меню нет.");
            }
        }

        scanner.close();
    }

    // Создание счёта
    private static void createAccount(
            Scanner scanner, BankService bank) {

        long balance = readLong(
                scanner, "Введите начальный баланс: ", 0);

        if (bank.createAccount(balance)) {
            System.out.println("Счёт успешно создан!");
        }
    }

    // Пополнение
    private static void depositMoney(
            Scanner scanner, BankService bank) {

        int id = readInt(scanner, "Номер счёта: ", 1);
        long amount = readLong(scanner, "Сумма пополнения: ", 1);

        if (bank.deposit(id, amount)) {
            System.out.println("Счёт успешно пополнен.");
        } else {
            System.out.println("Не удалось выполнить операцию.");
        }
    }

    // Снятие
    private static void withdrawMoney(
            Scanner scanner, BankService bank) {

        int id = readInt(scanner, "Номер счёта: ", 1);
        long amount = readLong(scanner, "Сумма снятия: ", 1);

        if (bank.withdraw(id, amount)) {
            System.out.println("Деньги успешно сняты.");
        } else {
            System.out.println("Недостаточно средств или неверный счёт.");
        }
    }

    // Перевод
    private static void transferMoney(
            Scanner scanner, BankService bank) {

        int from = readInt(scanner, "Счёт отправителя: ", 1);
        int to = readInt(scanner, "Счёт получателя: ", 1);
        long amount = readLong(scanner, "Сумма перевода: ", 1);

        if (bank.transfer(from, to, amount)) {
            System.out.println("Перевод успешно выполнен.");
        } else {
            System.out.println("Перевод отклонён.");
        }
    }

    // История операций
    private static void showHistory(BankService bank) {

        System.out.println("\n===== ИСТОРИЯ ОПЕРАЦИЙ =====");

        if (bank.getJournal().isEmpty()) {
            System.out.println("Операций пока нет.");
            return;
        }

        for (var transaction : bank.getJournal()) {
            System.out.println(transaction);
        }
    }

    // Многопоточная симуляция
    private static void runSimulation(
            Scanner scanner, BankService bank) {

        if (bank.getAccountsCount() < 2) {
            System.out.println("Для симуляции нужно минимум 2 счёта.");
            return;
        }

        int threads = readInt(
                scanner, "Количество потоков: ", 1);

        int operations = readInt(
                scanner, "Общее количество переводов: ", 1);

        BankSimulator.runSimulation(
                bank, threads, operations);
    }

    // Ввод целого числа
    private static int readInt(
            Scanner scanner, String message, int min) {

        while (true) {

            System.out.print(message);

            try {

                int value = Integer.parseInt(scanner.nextLine());

                if (value >= min) {
                    return value;
                }

                System.out.println("Значение должно быть не меньше "
                        + min + ".");

            } catch (NumberFormatException e) {

                System.out.println("Введите целое число.");
            }
        }
    }

    // Ввод суммы
    private static long readLong(
            Scanner scanner, String message, long min) {

        while (true) {

            System.out.print(message);

            try {

                long value = Long.parseLong(scanner.nextLine());

                if (value >= min) {
                    return value;
                }

                System.out.println("Значение должно быть не меньше "
                        + min + ".");

            } catch (NumberFormatException e) {

                System.out.println("Введите целое число.");
            }
        }
    }
}
