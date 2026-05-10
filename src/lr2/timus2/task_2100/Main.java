package lr2.timus2.task_2100;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        String inputFileName = "src/lr2/timus2/task_2100/input.txt";
        boolean onlineJudge = System.getProperty("ONLINE_JUDGE") != null;

        try (BufferedReader reader = onlineJudge
                ? new BufferedReader(new InputStreamReader(System.in))
                : new BufferedReader(new FileReader(inputFileName))) {

            String line = reader.readLine();
            int n = Integer.parseInt(line.trim());

            int totalGuests = 2;

            for (int i = 0; i < n; i++) {
                line = reader.readLine();
                if (line.endsWith("+one")) {
                    totalGuests += 2;
                } else {
                    totalGuests += 1;
                }
            }

            if (totalGuests == 13) {
                totalGuests++;
            }

            System.out.println(totalGuests * 100);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}