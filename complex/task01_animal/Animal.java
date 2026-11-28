public class Animal {
    protected final String name;

    public Animal(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Кличка животного не может быть пустой");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void makeSound() {
        System.out.println(name + " издаёт звук.");
    }
}
