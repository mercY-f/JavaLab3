public class Developer extends Employee {
    private final double projectBonusRate;

    public Developer(String name, double baseSalary, double projectBonusRate) {
        super(name, baseSalary);
        if (!Double.isFinite(projectBonusRate) || projectBonusRate < 0) {
            throw new IllegalArgumentException("Коэффициент премии не может быть отрицательным");
        }
        this.projectBonusRate = projectBonusRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary * (1.0 + projectBonusRate);
    }

    @Override
    public String getRole() {
        return "Разработчик";
    }
}
