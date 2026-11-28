public class Car {
    private String brand;
    private String model;
    private int year;

    public Car(String brand, String model, int year) {
        setBrand(brand);
        setModel(model);
        setYear(year);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Марка автомобиля не может быть пустой");
        }
        this.brand = brand.trim();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Модель автомобиля не может быть пустой");
        }
        this.model = model.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2100) {
            throw new IllegalArgumentException("Некорректный год выпуска: " + year);
        }
        this.year = year;
    }

    public void printInfo() {
        System.out.printf("Автомобиль: %s %s, год выпуска: %d%n", brand, model, year);
    }
}
