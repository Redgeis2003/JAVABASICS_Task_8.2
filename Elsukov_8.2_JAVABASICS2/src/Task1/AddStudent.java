package Task1;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class AddStudent {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        // Добавляем студентов (как было)
        Student student1 = new Student();
        student1.setName("Rodion Yelsukov");
        student1.setAge(23);
        student1.setGender("Male");
        students.add(student1);

        Student student2 = new Student("Valya Chuprina", 22, "Female");
        students.add(student2);

        Student student3 = new Student.Builder()
                .setName("Mikhail Aksenovich")
                .setAge(21)
                .setGender("Male")
                .build();
        students.add(student3);

        Student student4 = new Student.Builder()
                .setName("Sonya Krostileva")
                .setAge(19)
                .setGender("Female")
                .build();
        students.add(student4);

        Student student5 = new Student.Builder()
                .setName("Victor Milto")
                .setAge(22)
                .setGender("Male")
                .build();
        students.add(student5);

        Student student6 = new Student("Alexandra Popova", 23, "Female");
        students.add(student6);

        System.out.println("All students: ");
        for (Student s : students) {
            System.out.println(s);
        }

        // --- Запись в текстовый файл (читаемый) ---
        try (PrintWriter pw = new PrintWriter(new FileWriter("students.txt"))) {
            for (Student s : students) {
                // Формат: имя|возраст|пол
                pw.println(s.getName() + "|" + s.getAge() + "|" + s.getGender());
            }
            System.out.println("\nStudents saved to students.txt (text format)");
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }

        // --- Чтение из текстового файла ---
        ArrayList<Student> loadedStudents = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    String gender = parts[2];
                    loadedStudents.add(new Student(name, age, gender));
                }
            }
            System.out.println("\nStudents loaded from students.txt");
        } catch (IOException e) {
            System.out.println("Load error: " + e.getMessage());
            return;
        }

        // Фильтрация по полу
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nWhich gender to show? (Male/Female): ");
        String selectedGender = scanner.nextLine();

        System.out.println("\nStudents of gender: " + selectedGender);
        int count = 0;
        for (Student s : loadedStudents) {
            if (s.getGender().equals(selectedGender)) {
                System.out.println(s);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No students of this gender found");
        }

        scanner.close();
    }
}