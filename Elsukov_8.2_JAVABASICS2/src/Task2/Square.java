package Task2;

// Квадрат реализует интерфейс Shape
public class Square implements Shape {

    private double side;

    // Конструктор
    public Square(double side) {
        // Проверка: сторона должна быть положительной
        if (side <= 0) {
            throw new IllegalArgumentException("The side must be greater than zero, it was: " + side);
        }
        this.side = side;
    }

    // Площадь квадрата: сторона * сторона
    @Override
    public double getArea() {
        return side * side;
    }

    // Периметр квадрата: 4 * сторона
    @Override
    public double getPerimeter() {
        return 4 * side;
    }

    @Override
    public String toString() {
        return "Square (side = " + side + ")";
    }
}