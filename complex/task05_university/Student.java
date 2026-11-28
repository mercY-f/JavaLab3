public class Student {
    private final String name;
    private final int age;
    private final String group;

    public Student(String name, int age, String group) {
        if (name == null || name.isBlank() || group == null || group.isBlank()) {
            throw new IllegalArgumentException("Имя и группа студента не могут быть пустыми");
        }
        if (age < 15 || age > 100) {
            throw new IllegalArgumentException("Некорректный возраст: " + age);
        }
        this.name = name.trim();
        this.age = age;
        this.group = group.trim();
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGroup() { return group; }

    @Override
    public String toString() {
        return String.format("%s (%d лет, группа %s)", name, age, group);
    }
}
