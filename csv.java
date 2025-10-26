package summary;

import java.io.FileWriter;
import java.io.IOException;

public class csv {
    public static void main(String[] args) {
        String csvFile = "summary.csv";
        String[] header = {"Graph ID", "Algorithm", "MST Cost", "Operations", "Execution Time (ms)"};
        String[][] data = {
                {"1", "Prim", "11", "24", "0.0697"},
                {"1", "Kruskal", "11", "27", "14.5004"},
                {"2", "Prim", "30", "117", "0.0891"},
                {"2", "Kruskal", "30", "60", "0.1622"},
                {"3", "Prim", "105", "576", "0.2107"},
                {"3", "Kruskal", "105", "143", "0.1263"}
        };

        try (FileWriter writer = new FileWriter(csvFile)) {
            // Запись заголовка
            writer.append(String.join(",", header)).append("\n");

            // Запись данных
            for (String[] row : data) {
                writer.append(String.join(",", row)).append("\n");
            }

            System.out.println("CSV файл успешно создан: " + csvFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
