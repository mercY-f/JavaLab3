public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 01: Animal Hierarchy ===");
        Animal[] animals = {
            new Dog("Рекс"),
            new Cat("Мурка"),
            new Dog("Барон"),
            new Animal("Неизвестный зверь")
        };

        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}
