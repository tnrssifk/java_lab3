
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankTransaction {

    private String type;
    private int fromAccount;
    private int toAccount;
    private long amount;
    private LocalDateTime time;

    public BankTransaction(String type, int fromAccount,
                           int toAccount, long amount) {

        this.type = type;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

        String description;

        if (type.equals("Пополнение")) {
            description = "Пополнение счёта " + toAccount;

        } else if (type.equals("Снятие")) {
            description = "Снятие со счёта " + fromAccount;

        } else {
            description = "Счёт " + fromAccount
                    + " -> счёт " + toAccount;
        }

        return time.format(formatter)
                + " | " + type
                + " | " + description
                + " | Сумма: " + amount + " руб.";
    }
}
