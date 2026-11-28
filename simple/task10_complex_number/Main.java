public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 10: ComplexNumber ===");
        ComplexNumber c1 = new ComplexNumber(3.0, 4.0);
        ComplexNumber c2 = new ComplexNumber(1.5, -2.5);

        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("c1 + c2 = " + c1.add(c2));
        System.out.println("c1 - c2 = " + c1.subtract(c2));
        System.out.println("c1 - c1 = " + c1.subtract(c1));
    }
}
