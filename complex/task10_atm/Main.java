public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 10: ATM ===");
        ATM atm = new ATM(12000.0, 20000.0, 10000.0, 100);
        atm.checkBalance();

        atm.deposit(2500.0);
        atm.deposit(150.0);
        atm.withdraw(4500.0);
        atm.withdraw(11000.0);
        atm.withdraw(550.0);
        atm.withdraw(9000.0);
        atm.withdraw(5000.0);

        ATM lowBalanceAtm = new ATM(50000.0, 1000.0, 10000.0, 100);
        lowBalanceAtm.withdraw(2000.0);
        atm.checkBalance();
    }
}
