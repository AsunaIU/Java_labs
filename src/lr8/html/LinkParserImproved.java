package lr8.html;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class LinkParserImproved {
    private static final int MAX_RETRIES = 3;
    private static final String OUTPUT_FILE = "src/lr8/html/results.txt";
    private static final String URL = "https://itlearn.ru/first-steps";

    public static void main(String[] args) {
        Document doc = null;
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                doc = Jsoup.connect(URL).get();
                break;
            } catch (IOException e) {
                System.out.println("Ошибка подключения, попытка " + attempt + " из " + MAX_RETRIES + "...");
                if (attempt < MAX_RETRIES) {
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                } else {
                    System.out.println("Не удалось подключиться после " + MAX_RETRIES + " попыток.");
                    return;
                }
            }
        }

        if (doc == null) {
            return;
        }

        Elements links = doc.select("a[href]");
        int count = 0;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE))) {
            for (Element link : links) {
                String href = link.attr("abs:href");
                writer.write(href);
                writer.newLine();
                count++;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        System.out.println("Записано ссылок: " + count);
        System.out.println("Результаты сохранены в results.txt");
    }
}
