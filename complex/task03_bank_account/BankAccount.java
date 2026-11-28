public class BankAccount {
    private final String accountNumber;
    private final String owner;
    private double balance;

    public BankAccount(String accountNumber, String owner, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank() || owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Номер счёта и владелец не могут быть пустыми");
        }
        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.accountNumber = accountNumber.trim();
        this.owner = owner.trim();
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Ошибка пополнения: сумма должна быть > 0");
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Ошибка снятия: сумма должна быть > 0");
            return false;
        }
        if (amount > balance) {
            System.out.printf("Ошибка снятия на счёте %s: недостаточно средств%n", accountNumber);
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(BankAccount target, double amount) {
        if (target == null) {
            System.out.println("Ошибка перевода: счёт получателя не задан");
            return false;
        }
        if (target == this || this.accountNumber.equals(target.accountNumber)) {
            System.out.println("Ошибка перевода: нельзя переводить средства самому себе (" + accountNumber + ")");
            return false;
        }
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Ошибка перевода: некорректная сумма " + amount);
            return false;
        }
        if (amount > this.balance) {
            System.out.printf("Ошибка перевода %.2f со счёта %s: недостаточно средств (баланс %.2f)%n",
                    amount, accountNumber, balance);
            return false;
        }
        this.balance -= amount;
        target.balance += amount;
        System.out.printf("Перевод %.2f со счёта %s (%s) на счёт %s (%s) выполнен успешно.%n",
                amount, this.accountNumber, this.owner, target.accountNumber, target.owner);
        return true;
    }

    @Override
    public String toString() {
        return String.format("Счёт %s (%s): %.2f руб.", accountNumber, owner, balance);
    }
}
