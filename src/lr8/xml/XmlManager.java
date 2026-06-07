package lr8.xml;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class XmlManager {
    private static final String FILE_PATH = "src/lr8/xml/tasks.xml";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Меню XML-менеджера задач ===");
            System.out.println("1 - Добавить задачу");
            System.out.println("2 - Поиск по статусу");
            System.out.println("3 - Удалить задачу по названию");
            System.out.println("0 - Выход");
            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": addTask(scanner); break;
                case "2": searchByStatus(scanner); break;
                case "3": deleteByTitle(scanner); break;
                case "0": System.out.println("Выход."); return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void addTask(Scanner scanner) {
        try {
            File file = new File(FILE_PATH);
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            doc.getDocumentElement().normalize();

            System.out.print("Введите название задачи: ");
            String title = scanner.nextLine();
            System.out.print("Введите описание: ");
            String description = scanner.nextLine();
            System.out.print("Введите срок (ГГГГ-ММ-ДД): ");
            String deadline = scanner.nextLine();
            System.out.print("Введите статус (новая/в работе/выполнена): ");
            String status = scanner.nextLine();

            Element newTask = doc.createElement("task");

            Element titleEl = doc.createElement("title");
            titleEl.appendChild(doc.createTextNode(title));
            newTask.appendChild(titleEl);

            Element descEl = doc.createElement("description");
            descEl.appendChild(doc.createTextNode(description));
            newTask.appendChild(descEl);

            Element deadlineEl = doc.createElement("deadline");
            deadlineEl.appendChild(doc.createTextNode(deadline));
            newTask.appendChild(deadlineEl);

            Element statusEl = doc.createElement("status");
            statusEl.appendChild(doc.createTextNode(status));
            newTask.appendChild(statusEl);

            doc.getDocumentElement().appendChild(newTask);

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(file);
            transformer.transform(source, result);
            System.out.println("Задача успешно добавлена!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void searchByStatus(Scanner scanner) {
        try {
            File file = new File(FILE_PATH);
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            doc.getDocumentElement().normalize();

            System.out.print("Введите статус для поиска: ");
            String searchStatus = scanner.nextLine();

            NodeList taskList = doc.getElementsByTagName("task");
            boolean found = false;
            for (int i = 0; i < taskList.getLength(); i++) {
                Node node = taskList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;
                    String status = element.getElementsByTagName("status").item(0).getTextContent();
                    if (status.equalsIgnoreCase(searchStatus)) {
                        found = true;
                        System.out.println("\n--- Найдена задача ---");
                        System.out.println("Название: " + element.getElementsByTagName("title").item(0).getTextContent());
                        System.out.println("Описание: " + element.getElementsByTagName("description").item(0).getTextContent());
                        System.out.println("Срок: " + element.getElementsByTagName("deadline").item(0).getTextContent());
                        System.out.println("Статус: " + status);
                    }
                }
            }
            if (!found) {
                System.out.println("Задач со статусом \"" + searchStatus + "\" не найдено.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteByTitle(Scanner scanner) {
        try {
            File file = new File(FILE_PATH);
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            doc.getDocumentElement().normalize();

            System.out.print("Введите название задачи для удаления: ");
            String deleteTitle = scanner.nextLine();

            NodeList taskList = doc.getElementsByTagName("task");
            boolean deleted = false;
            for (int i = 0; i < taskList.getLength(); i++) {
                Node node = taskList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;
                    String title = element.getElementsByTagName("title").item(0).getTextContent();
                    if (title.equalsIgnoreCase(deleteTitle)) {
                        node.getParentNode().removeChild(node);
                        deleted = true;
                        System.out.println("Задача \"" + deleteTitle + "\" успешно удалена!");
                        break;
                    }
                }
            }

            if (!deleted) {
                System.out.println("Задача с названием \"" + deleteTitle + "\" не найдена.");
                return;
            }

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(file);
            transformer.transform(source, result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
