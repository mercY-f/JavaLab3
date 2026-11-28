public class University {
    private final String name;
    private final Student[] students;
    private int count;

    public University(String name, int capacity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название университета не может быть пустым");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }
        this.name = name.trim();
        this.students = new Student[capacity];
        this.count = 0;
    }

    public boolean addStudent(Student student) {
        if (student == null) {
            System.out.println("Ошибка: нельзя зачислить null");
            return false;
        }
        if (count >= students.length) {
            System.out.println("Не удалось зачислить " + student.getName() + ": достигнут лимит мест (" + students.length + ")");
            return false;
        }
        students[count++] = student;
        return true;
    }

    public void printStudents() {
        System.out.println("Университет \"" + name + "\" — список студентов (" + count + "/" + students.length + "):");
        if (count == 0) {
            System.out.println("  Список пуст.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.printf("  %d. %s%n", i + 1, students[i]);
        }
    }
}
