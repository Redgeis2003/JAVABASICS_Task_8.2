package Task2;

// Круг реализует интерфейс Shape
public class Circle implements Shape {

    private double radius;

    // Конструктор
    public Circle(double radius) {
        // Проверка: радиус должен быть положительным
        if (radius <= 0) {
            throw new IllegalArgumentException("The radius must be greater than zero, it was: " + radius);
        }
        this.radius = radius;
    }

    // Площадь круга: π * r ^ 2
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Периметр круга (длина окружности): 2 * π * r
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    // Вывод
    @Override
    public String toString() {
        return "Circle (radius: " + radius + ")";
    }
}