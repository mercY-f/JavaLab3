public abstract class Employee {
    protected final String name;
    protected final double baseSalary;

    protected Employee(String name, double baseSalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя сотрудника не может быть пустым");
        }
        if (!Double.isFinite(baseSalary) || baseSalary < 0) {
            throw new IllegalArgumentException("Базовый оклад не может быть отрицательным");
        }
        this.name = name.trim();
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    public abstract double calculateSalary();

    public String getRole() {
        return "Сотрудник";
    }
}
