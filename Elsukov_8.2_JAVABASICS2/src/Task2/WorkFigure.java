package Task2;

import java.io.*;
import java.util.ArrayList;

// Программа читает данные о фигурах из файла и вычисляет площади
public class WorkFigure {

    public static void main(String[] args) {

        // 1 Создание файла с данными
        createDataFile();

        // 2 Чтение файла и создание фигуры
        ArrayList<Shape> shapes = new ArrayList<>();

        // Чтение файла построчно
        try (BufferedReader reader = new BufferedReader(new FileReader("shapes.txt"))) {
            String line;
            int lineNumber = 0;

            System.out.println("Reading a file: ");

            // Читаю каждую строку, пока не кончатся
            while ((line = reader.readLine()) != null) {
                lineNumber++;

                try {
                    // Разбиваю строку на части по пробелам
                    String[] parts = line.trim().split(" ");

                    if (parts.length == 0) {
                        continue;
                    }

                    String shapeType = parts[0].toLowerCase();  // Тип фигуры
                    System.out.print("Line: " + lineNumber + " (" + shapeType + "): ");

                    // В зависимости от типа создаю нужную фигуру
                    switch (shapeType) {
                        case "circle" -> {
                            // Для круга нужен один параметр - радиус
                            if (parts.length < 2) {
                                throw new IllegalArgumentException("There are not enough parameters for the circle");
                            }
                            double radius = Double.parseDouble(parts[1]);
                            Circle circle = new Circle(radius);
                            shapes.add(circle);
                            System.out.println("generated " + circle);
                        }
                        case "square" -> {
                            // Для квадрата нужна одна сторона
                            if (parts.length < 2) {
                                throw new IllegalArgumentException("There are not enough parameters for the square");
                            }
                            double side = Double.parseDouble(parts[1]);
                            Square square = new Square(side);
                            shapes.add(square);
                            System.out.println("generated " + square);
                        }
                        case "rectangle" -> {
                            // Для прямоугольника нужны ширина и высота
                            if (parts.length < 3) {
                                throw new IllegalArgumentException("There are not enough parameters for the rectangle");
                            }
                            double width = Double.parseDouble(parts[1]);
                            double height = Double.parseDouble(parts[2]);
                            Rectangle rectangle = new Rectangle(width, height);
                            shapes.add(rectangle);
                            System.out.println("generated " + rectangle);
                        }
                        default ->
                            // Неизвестный тип фигуры
                                throw new IllegalArgumentException("Unknown type of figure: " + shapeType);
                    }

                } catch (NumberFormatException e) {
                    // Ошибка: вместо числа написано что-то другое
                    System.out.println("Error the numbers are not written correctly: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    // Ошибка: неправильные данные (отрицательная сторона и т.д.)
                    System.out.println("Error: " + e.getMessage());
                } catch (Exception e) {
                    // Говорит об ошибке
                    System.out.println("Error: " + e.getMessage());
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File shapes.txt not found");
            return;
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
            return;
        }

        // 3 Выводит все созданные фигуры
        System.out.println("\nAll shapes: ");
        for (Shape s : shapes) {
            System.out.println(s);
        }

        // 4 Выводит площади и периметр
        System.out.println("\nSquares and perimeters: ");
        for (Shape s : shapes) {
            System.out.println(s);
            System.out.println(" Squares: " + s.getArea());
            System.out.println(" Perimeters: " + s.getPerimeter());
            System.out.println();
        }
    }

    // Метод для создания файла с данными
    private static void createDataFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("shapes.txt"))) {
            // Записываю разные фигуры, формат: тип_фигуры параметр1 параметр2 ...
            writer.write("Circle 5");
            writer.newLine();

            writer.write("Square 4");
            writer.newLine();

            writer.write("Rectangle 3 6");
            writer.newLine();

            writer.write("Circle -2");  // отрицательный радиус будет ошибкой
            writer.newLine();

            writer.write("Square 0");  // сторона ноль будет ошибкой
            writer.newLine();

            writer.write("Rectangle 2 -5");  // отрицательная высота будет ошибкой
            writer.newLine();

            writer.write("Triangle 3 4 5");  // неизвестная фигура будет ошибкой
            writer.newLine();

            writer.write("Circle ABC");  // если не число будет ошибка
            writer.newLine();

            writer.write("Square 7");
            writer.newLine();

            writer.write("Rectangle 4 8");
            writer.newLine();

            writer.write("Circle 10");
            writer.newLine();

            System.out.println("The file shapes.txt created with test data");

        } catch (IOException e) {
            System.out.println("Error when creating the file: " + e.getMessage());
        }
    }
}