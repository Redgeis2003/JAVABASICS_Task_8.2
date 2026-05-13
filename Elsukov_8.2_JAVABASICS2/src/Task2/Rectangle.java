package Task2;

// Прямоугольник реализует интерфейс Shape
public class Rectangle implements Shape {

    private double width;
    private double height;

    // Конструктор
    public Rectangle(double width, double height) {
        // Проверка: стороны должны быть положительными
        if (width <= 0) {
            throw new IllegalArgumentException("The width must be greater than zero, it was: " + width);
        }
        if (height <= 0) {
            throw new IllegalArgumentException("The height must be greater than zero, It was: " + height);
        }
        this.width = width;
        this.height = height;
    }

    // Площадь прямоугольника: ширина * высота
    @Override
    public double getArea() {
        return width * height;
    }

    // Периметр прямоугольника: 2 * (ширина + высота)
    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle (width: " + width + ", height: " + height + ")";
    }
}