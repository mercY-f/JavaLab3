public class Triangle {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        if (!exists(a, b, c)) {
            throw new IllegalArgumentException(
                    String.format("Треугольник со сторонами (%.2f, %.2f, %.2f) не существует", a, b, c));
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public static boolean exists(double a, double b, double c) {
        return Double.isFinite(a) && Double.isFinite(b) && Double.isFinite(c)
                && a > 0 && b > 0 && c > 0
                && (a + b > c) && (a + c > b) && (b + c > a);
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    public double getArea() {
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public void printInfo() {
        System.out.printf("Треугольник (%.2f, %.2f, %.2f): площадь по Герону = %.2f%n",
                a, b, c, getArea());
    }
}
