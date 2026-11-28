public class Manager extends Employee {
    private final double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        if (!Double.isFinite(bonus) || bonus < 0) {
            throw new IllegalArgumentException("Премия не может быть отрицательной");
        }
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }

    @Override
    public String getRole() {
        return "Менеджер";
    }
}
