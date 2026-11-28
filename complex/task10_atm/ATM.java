public class ATM {
    private double atmCash;
    private double accountBalance;
    private final double maxPerWithdrawal;
    private final int banknoteStep;

    public ATM(double initialAtmCash, double initialAccountBalance, double maxPerWithdrawal, int banknoteStep) {
        if (!Double.isFinite(initialAtmCash) || initialAtmCash < 0) {
            throw new IllegalArgumentException("Начальный остаток в банкомате не может быть отрицательным");
        }
        if (!Double.isFinite(initialAccountBalance) || initialAccountBalance < 0) {
            throw new IllegalArgumentException("Начальный баланс счёта не может быть отрицательным");
        }
        if (!Double.isFinite(maxPerWithdrawal) || maxPerWithdrawal <= 0) {
            throw new IllegalArgumentException("Лимит на операцию должен быть положительным");
        }
        if (banknoteStep <= 0) {
            throw new IllegalArgumentException("Кратность купюр должна быть положительной");
        }
        this.atmCash = initialAtmCash;
        this.accountBalance = initialAccountBalance;
        this.maxPerWithdrawal = maxPerWithdrawal;
        this.banknoteStep = banknoteStep;
    }

    private boolean isMultipleOfBanknote(double amount) {
        return Math.abs(amount - Math.rint(amount)) < 1e-9 && ((long) Math.rint(amount)) % banknoteStep == 0;
    }

    public double checkBalance() {
        System.out.printf("Баланс счёта: %.2f руб. (наличных в банкомате: %.2f руб.)%n", accountBalance, atmCash);
        return accountBalance;
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Пополнение отклонено: сумма должна быть положительной");
            return false;
        }
        if (!isMultipleOfBanknote(amount)) {
            System.out.printf("Пополнение отклонено: сумма %.2f должна быть кратна %d руб.%n", amount, banknoteStep);
            return false;
        }
        accountBalance += amount;
        atmCash += amount;
        System.out.printf("Внесено %.2f руб. Новый баланс счёта: %.2f руб.%n", amount, accountBalance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Снятие отклонено: сумма должна быть положительной");
            return false;
        }
        if (!isMultipleOfBanknote(amount)) {
            System.out.printf("Снятие отклонено: сумма %.2f должна быть кратна %d руб.%n", amount, banknoteStep);
            return false;
        }
        if (amount > maxPerWithdrawal) {
            System.out.printf("Снятие отклонено: превышен разовый лимит %.2f руб. (запрошено %.2f)%n",
                    maxPerWithdrawal, amount);
            return false;
        }
        if (amount > accountBalance) {
            System.out.printf("Снятие отклонено: недостаточно средств на счёте (баланс %.2f руб.)%n", accountBalance);
            return false;
        }
        if (amount > atmCash) {
            System.out.printf("Снятие отклонено: недостаточно наличных в банкомате (доступно %.2f руб.)%n", atmCash);
            return false;
        }
        accountBalance -= amount;
        atmCash -= amount;
        System.out.printf("Выдано %.2f руб. Остаток на счёте: %.2f руб., в банкомате: %.2f руб.%n",
                amount, accountBalance, atmCash);
        return true;
    }
}
