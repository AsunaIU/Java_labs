package lr7.tasks;

import java.io.*;

public class SerializationTask {
    public static void main(String[] args) {

        String filePath = "src/lr7/tasks/student.ser";

        Student student = new Student("Иван Петров", 22, 4.7, "М-101");
        System.out.println("Исходный объект: " + student);

        // Сериализация
        try (FileOutputStream   fileOut = new FileOutputStream(filePath);
             ObjectOutputStream out     = new ObjectOutputStream(fileOut)) {

            out.writeObject(student);
            System.out.println("Объект записан в файл: " + filePath);

        } catch (IOException e) {
            System.out.println("Ошибка при сериализации: " + e.getMessage());
            return;
        }
        // Десериализация
        try (FileInputStream   fileIn = new FileInputStream(filePath);
             ObjectInputStream in     = new ObjectInputStream(fileIn)) {

            Student restored = (Student) in.readObject();
            System.out.println("Объект восстановлен из файла:");
            System.out.println("  Имя:     " + restored.getName());
            System.out.println("  Возраст: " + restored.getAge());
            System.out.println("  GPA:     " + restored.getGpa());
            System.out.println("  Группа:  " + restored.getGroup());

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Ошибка при десериализации: " + e.getMessage());
        }
    }
}