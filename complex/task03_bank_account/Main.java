public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 03: BankAccount Transfers ===");
        BankAccount alice = new BankAccount("ACC-001", "Алиса", 5000.0);
        BankAccount bob = new BankAccount("ACC-002", "Боб", 1200.0);

        System.out.println(alice);
        System.out.println(bob);

        alice.transfer(bob, 1500.0);
        alice.transfer(alice, 500.0);
        alice.transfer(bob, 10000.0);
        alice.transfer(bob, -100.0);
        alice.transfer(bob, Double.NaN);

        System.out.println("Итог:");
        System.out.println(alice);
        System.out.println(bob);
    }
}
