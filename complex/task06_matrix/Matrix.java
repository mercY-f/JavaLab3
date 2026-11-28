public class Matrix {
    private final int rows;
    private final int cols;
    private final double[][] data;

    public Matrix(double[][] source) {
        if (source == null || source.length == 0 || source[0] == null || source[0].length == 0) {
            throw new IllegalArgumentException("Матрица не может быть пустой");
        }
        this.rows = source.length;
        this.cols = source[0].length;
        this.data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            if (source[i] == null || source[i].length != cols) {
                throw new IllegalArgumentException("Все строки матрицы должны иметь одинаковую длину");
            }
            for (int j = 0; j < cols; j++) {
                if (!Double.isFinite(source[i][j])) {
                    throw new IllegalArgumentException("Элемент матрицы должен быть конечным числом");
                }
                this.data[i][j] = source[i][j];
            }
        }
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public Matrix add(Matrix other) {
        if (other == null) {
            throw new IllegalArgumentException("Вторая матрица не может быть null");
        }
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException(String.format(
                    "Несовместимые размерности для сложения: (%dx%d) и (%dx%d)",
                    this.rows, this.cols, other.rows, other.cols));
        }
        double[][] result = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = this.data[i][j] + other.data[i][j];
            }
        }
        return new Matrix(result);
    }

    public Matrix multiply(Matrix other) {
        if (other == null) {
            throw new IllegalArgumentException("Вторая матрица не может быть null");
        }
        if (this.cols != other.rows) {
            throw new IllegalArgumentException(String.format(
                    "Несовместимые размерности для умножения: (%dx%d) и (%dx%d)",
                    this.rows, this.cols, other.rows, other.cols));
        }
        double[][] result = new double[this.rows][other.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                double sum = 0;
                for (int k = 0; k < this.cols; k++) {
                    sum += this.data[i][k] * other.data[k][j];
                }
                result[i][j] = sum;
            }
        }
        return new Matrix(result);
    }

    public void print(String title) {
        System.out.println(title + " (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            System.out.print("  [ ");
            for (int j = 0; j < cols; j++) {
                System.out.printf("%7.2f ", data[i][j]);
            }
            System.out.println("]");
        }
    }
}
