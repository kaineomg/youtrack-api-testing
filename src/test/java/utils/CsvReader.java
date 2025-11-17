package utils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CsvReader {

    public static List<String> readNamesFromCsv(String fileName) {
        InputStream inputStream = CsvReader.class.getClassLoader().getResourceAsStream(fileName);
        if (inputStream == null) {
            System.err.println(fileName + "' не найден");
            throw new RuntimeException("CSV файл '" + fileName + "' не найден в classpath (например, src/test/resources)!");
        }
        List<String> names = new ArrayList<>();
        try (Scanner scanner = new Scanner(inputStream)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    if (line.startsWith("\uFEFF")) {
                        line = line.substring(1);
                    }
                    names.add(line);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка чтения CSV: " + e.getMessage(), e);
        }

        System.out.println("Данные в CSV:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i + 1) + " " + names.get(i));
        }
        return names;
    }
}