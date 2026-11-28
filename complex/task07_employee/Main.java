public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 07: Employee Polymorphism ===");
        Employee[] staff = {
            new Manager("Игорь Волков", 120000, 35000),
            new Developer("Ольга Белова", 150000, 0.25),
            new Developer("Сергей Лебедев", 110000, 0.15)
        };

        double totalPayroll = 0;
        for (Employee emp : staff) {
            double salary = emp.calculateSalary();
            totalPayroll += salary;
            System.out.printf("%s %s: оклад %.2f -> итоговая зарплата %.2f руб.%n",
                    emp.getRole(), emp.getName(), emp.getBaseSalary(), salary);
        }
        System.out.printf("Общий фонд оплаты труда: %.2f руб.%n", totalPayroll);
    }
}
