public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 06: Account ===");
        Account acc = new Account("4081781000001", 1000.0);
        System.out.printf("Открыт счёт %s, баланс: %.2f%n", acc.getAccountNumber(), acc.getBalance());

        acc.deposit(500.0);
        acc.withdraw(300.0);
        acc.withdraw(5000.0);
        acc.deposit(-50.0);
        acc.deposit(Double.NaN);
    }
}
