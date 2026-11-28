public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 06: Matrix ===");
        Matrix a = new Matrix(new double[][]{{1, 2}, {3, 4}});
        Matrix b = new Matrix(new double[][]{{5, 6}, {7, 8}});
        Matrix c = new Matrix(new double[][]{{1, 0, 2}, {-1, 3, 1}});

        a.print("A");
        b.print("B");
        a.add(b).print("A + B");
        a.multiply(c).print("A * C");

        try {
            a.add(c);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка ошибки сложения: " + e.getMessage());
        }

        try {
            c.multiply(a);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка ошибки умножения: " + e.getMessage());
        }
    }
}
