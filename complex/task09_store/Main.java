public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 09: Store ===");
        Store store = new Store("ТехноМаркет");
        store.addProduct(new Product("Клавиатура", 3500.0, 10));
        store.addProduct(new Product("Мышь", 1500.0, 5));

        store.printInventory();
        store.buyProduct("Клавиатура", 3);
        store.writeOffProduct("Мышь", 2);
        store.buyProduct("Мышь", 10);
        store.writeOffProduct("Монитор", 1);
        store.printInventory();
    }
}
