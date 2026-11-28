import java.util.ArrayList;
import java.util.List;

public class Store {
    private final String storeName;
    private final List<Product> products = new ArrayList<>();

    public Store(String storeName) {
        if (storeName == null || storeName.isBlank()) {
            throw new IllegalArgumentException("Название магазина не может быть пустым");
        }
        this.storeName = storeName.trim();
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        products.add(product);
    }

    private Product findProduct(String name) {
        if (name == null) return null;
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name.trim())) {
                return p;
            }
        }
        return null;
    }

    public boolean buyProduct(String name, int amount) {
        Product p = findProduct(name);
        if (p == null) {
            System.out.println("Покупка отклонена: товар не найден — " + name);
            return false;
        }
        if (amount <= 0) {
            System.out.println("Покупка отклонена: количество должно быть > 0");
            return false;
        }
        if (!p.decreaseQuantity(amount)) {
            System.out.printf("Покупка отклонена: недостаточно товара '%s' (запрошено %d, на складе %d)%n",
                    p.getName(), amount, p.getQuantity());
            return false;
        }
        double cost = p.getPrice() * amount;
        System.out.printf("Покупка: %s x%d на сумму %.2f руб. Остаток: %d шт.%n",
                p.getName(), amount, cost, p.getQuantity());
        return true;
    }

    public boolean writeOffProduct(String name, int amount) {
        Product p = findProduct(name);
        if (p == null) {
            System.out.println("Списание отклонено: товар не найден — " + name);
            return false;
        }
        if (amount <= 0) {
            System.out.println("Списание отклонено: количество должно быть > 0");
            return false;
        }
        if (!p.decreaseQuantity(amount)) {
            System.out.printf("Списание отклонено: на складе '%s' только %d шт., нельзя списать %d%n",
                    p.getName(), p.getQuantity(), amount);
            return false;
        }
        System.out.printf("Списание (брак/истечение срока): %s x%d. Остаток: %d шт.%n",
                p.getName(), amount, p.getQuantity());
        return true;
    }

    public void printInventory() {
        System.out.println("Склад магазина \"" + storeName + "\":");
        for (Product p : products) {
            System.out.println("  - " + p);
        }
    }
}
