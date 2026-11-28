public class ComplexNumber {
    private final double real;
    private final double imaginary;

    public ComplexNumber(double real, double imaginary) {
        if (!Double.isFinite(real) || !Double.isFinite(imaginary)) {
            throw new IllegalArgumentException("Компоненты комплексного числа должны быть конечными");
        }
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    public ComplexNumber add(ComplexNumber other) {
        if (other == null) {
            throw new IllegalArgumentException("Слагаемое не может быть null");
        }
        return new ComplexNumber(this.real + other.real, this.imaginary + other.imaginary);
    }

    public ComplexNumber subtract(ComplexNumber other) {
        if (other == null) {
            throw new IllegalArgumentException("Вычитаемое не может быть null");
        }
        return new ComplexNumber(this.real - other.real, this.imaginary - other.imaginary);
    }

    @Override
    public String toString() {
        String sign = imaginary >= 0 ? "+" : "-";
        return String.format("%.2f %s %.2fi", real, sign, Math.abs(imaginary));
    }
}
