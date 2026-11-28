public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 08: Vector3D ===");
        Vector3D v1 = new Vector3D(1, 0, 0);
        Vector3D v2 = new Vector3D(0, 1, 0);
        Vector3D v3 = new Vector3D(3, 4, 12);

        System.out.println("v1 = " + v1 + ", длина = " + String.format("%.2f", v1.length()));
        System.out.println("v3 = " + v3 + ", длина = " + String.format("%.2f", v3.length()));
        System.out.println("v1 · v2 (скалярное) = " + String.format("%.2f", v1.dotProduct(v2)));
        System.out.println("v1 × v2 (векторное) = " + v1.crossProduct(v2));
        System.out.println("v3 · v1 = " + String.format("%.2f", v3.dotProduct(v1)));
        System.out.println("v3 × v2 = " + v3.crossProduct(v2));
    }
}
