public class Account {
    private final String accountNumber;
    private double balance;

    public Account(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Номер счёта не может быть пустым");
        }
        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.accountNumber = accountNumber.trim();
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Ошибка пополнения: сумма должна быть положительной (" + amount + ")");
            return false;
        }
        balance += amount;
        System.out.printf("Счёт %s пополнен на %.2f. Новый баланс: %.2f%n", accountNumber, amount, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Ошибка снятия: сумма должна быть положительной (" + amount + ")");
            return false;
        }
        if (amount > balance) {
            System.out.printf("Ошибка снятия %.2f со счёта %s: недостаточно средств (баланс %.2f)%n",
                    amount, accountNumber, balance);
            return false;
        }
        balance -= amount;
        System.out.printf("Со счёта %s снято %.2f. Остаток: %.2f%n", accountNumber, amount, balance);
        return true;
    }
}
