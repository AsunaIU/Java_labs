package lr8.json;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Iterator;
import java.util.Scanner;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonManager {
    private static final String FILE_PATH = "src/lr8/json/tasks.json";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Меню JSON-менеджера задач ===");
            System.out.println("1 - Поиск по статусу");
            System.out.println("2 - Добавить задачу");
            System.out.println("3 - Удалить задачу по названию");
            System.out.println("0 - Выход");
            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": searchByStatus(scanner); break;
                case "2": addTask(scanner); break;
                case "3": deleteByTitle(scanner); break;
                case "0": System.out.println("Выход."); return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void searchByStatus(Scanner scanner) {
        try {
            JSONParser parser = new JSONParser();
            Object obj = parser.parse(new FileReader(FILE_PATH));
            JSONObject jsonObject = (JSONObject) obj;
            JSONArray jsonArray = (JSONArray) jsonObject.get("tasks");

            System.out.print("Введите статус для поиска: ");
            String searchStatus = scanner.nextLine();

            System.out.println("\n--- Результаты поиска ---");
            boolean found = false;
            for (Object o : jsonArray) {
                JSONObject task = (JSONObject) o;
                if (task.get("status").toString().equalsIgnoreCase(searchStatus)) {
                    found = true;
                    System.out.println("Название: " + task.get("title"));
                    System.out.println("Описание: " + task.get("description"));
                    System.out.println("Срок: " + task.get("deadline"));
                    System.out.println("Статус: " + task.get("status"));
                    System.out.println();
                }
            }
            if (!found) {
                System.out.println("Задач со статусом \"" + searchStatus + "\" не найдено.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addTask(Scanner scanner) {
        try {
            JSONParser parser = new JSONParser();
            Object obj = parser.parse(new FileReader(FILE_PATH));
            JSONObject jsonObject = (JSONObject) obj;
            JSONArray jsonArray = (JSONArray) jsonObject.get("tasks");

            System.out.print("Введите название задачи: ");
            String title = scanner.nextLine();
            System.out.print("Введите описание: ");
            String description = scanner.nextLine();
            System.out.print("Введите срок (ГГГГ-ММ-ДД): ");
            String deadline = scanner.nextLine();
            System.out.print("Введите статус (новая/в работе/выполнена): ");
            String status = scanner.nextLine();

            JSONObject newTask = new JSONObject();
            newTask.put("title", title);
            newTask.put("description", description);
            newTask.put("deadline", deadline);
            newTask.put("status", status);

            jsonArray.add(newTask);

            try (FileWriter file = new FileWriter(FILE_PATH)) {
                file.write(jsonObject.toJSONString());
                System.out.println("Задача успешно добавлена!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteByTitle(Scanner scanner) {
        try {
            JSONParser parser = new JSONParser();
            Object obj = parser.parse(new FileReader(FILE_PATH));
            JSONObject jsonObject = (JSONObject) obj;
            JSONArray jsonArray = (JSONArray) jsonObject.get("tasks");

            System.out.print("Введите название задачи для удаления: ");
            String deleteTitle = scanner.nextLine();

            boolean deleted = false;
            Iterator<JSONObject> iterator = jsonArray.iterator();
            while (iterator.hasNext()) {
                JSONObject task = iterator.next();
                if (task.get("title").toString().equalsIgnoreCase(deleteTitle)) {
                    iterator.remove();
                    deleted = true;
                    System.out.println("Задача \"" + deleteTitle + "\" успешно удалена!");
                    break;
                }
            }

            if (!deleted) {
                System.out.println("Задача с названием \"" + deleteTitle + "\" не найдена.");
                return;
            }

            try (FileWriter file = new FileWriter(FILE_PATH)) {
                file.write(jsonObject.toJSONString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
