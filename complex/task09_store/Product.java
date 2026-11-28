public class Product {
    private final String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название товара не может быть пустым");
        }
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Цена должна быть положительной: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным: " + quantity);
        }
        this.name = name.trim();
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public boolean decreaseQuantity(int amount) {
        if (amount <= 0 || amount > quantity) {
            return false;
        }
        quantity -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s — %.2f руб. (остаток: %d шт.)", name, price, quantity);
    }
}
