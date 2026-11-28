public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 05: University ===");
        University uni = new University("Политех", 3);
        uni.addStudent(new Student("Дмитрий Соколов", 19, "ИВТ-11"));
        uni.addStudent(new Student("Елена Кузнецова", 20, "ИВТ-12"));
        uni.addStudent(new Student("Максим Орлов", 18, "ПИ-10"));
        uni.addStudent(new Student("Лишний Студент", 21, "ПИ-10"));

        uni.printStudents();
    }
}
