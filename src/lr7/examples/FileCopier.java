package lr7.examples;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCopier {
    public static void main(String[] args) throws IOException {

        FileReader reader = new FileReader("src/lr7/examples/input.txt");
        FileWriter writer = new FileWriter("src/lr7/examples/output.txt");

        int c;
        while ((c = reader.read()) != -1) {
            writer.write(c);
        }
        reader.close();
        writer.close();
        System.out.println("Файл скопирован успешно!");
    }
}
