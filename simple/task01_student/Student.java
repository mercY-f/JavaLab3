public class Student {
    private String name;
    private int age;
    private String group;

    public Student(String name, int age, String group) {
        setName(name);
        setAge(age);
        setGroup(group);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя студента не может быть пустым");
        }
        this.name = name.trim();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 15 || age > 100) {
            throw new IllegalArgumentException("Некорректный возраст студента: " + age);
        }
        this.age = age;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        if (group == null || group.isBlank()) {
            throw new IllegalArgumentException("Название группы не может быть пустым");
        }
        this.group = group.trim();
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format("Студент: %s, возраст: %d, группа: %s", name, age, group);
    }
}
