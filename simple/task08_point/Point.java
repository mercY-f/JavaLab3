public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        setX(x);
        setY(y);
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        if (!Double.isFinite(x)) {
            throw new IllegalArgumentException("Координата x должна быть конечным числом");
        }
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        if (!Double.isFinite(y)) {
            throw new IllegalArgumentException("Координата y должна быть конечным числом");
        }
        this.y = y;
    }

    public double distanceTo(Point other) {
        if (other == null) {
            throw new IllegalArgumentException("Целевая точка не может быть null");
        }
        return Math.hypot(this.x - other.x, this.y - other.y);
    }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f)", x, y);
    }
}
