package lr7.examples;

import java.io.*;
import java.util.Scanner;

public class SerializationExample {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя: ");
        String name = scanner.nextLine();
        System.out.print("Введите возраст: ");
        int age = Integer.parseInt(scanner.nextLine());
        scanner.close();
        Person person = new Person(name, age);

        // Сериализация — запись объекта в файл
        try (FileOutputStream   fileOut = new FileOutputStream("src/lr7/examples/person.ser");
             ObjectOutputStream out     = new ObjectOutputStream(fileOut)) {
            out.writeObject(person);
            System.out.println("Объект сериализован и сохранён в person.ser");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Десериализация — восстановление объекта из файла
        try (FileInputStream   fileIn = new FileInputStream("src/lr7/examples/person.ser");
             ObjectInputStream in     = new ObjectInputStream(fileIn)) {
            Person restored = (Person) in.readObject();
            System.out.println("Объект восстановлен: имя = " + restored.getName()
                    + ", возраст = " + restored.getAge());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

