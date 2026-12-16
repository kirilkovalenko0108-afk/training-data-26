import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;

/**
 * Клас DataFileHandler управляє роботою з файлами даних Byte.
 */
public class DataFileHandler {
    /**
     * Завантажує масив об'єктів Byte з файлу (UTF-8, одне значення в рядку).
     *
     * @param filePath Шлях до файлу з даними.
     * @return Масив об'єктів Byte.
     */
    public static Byte[] loadArrayFromFile(String filePath) {
        Byte[] temporaryArray = new Byte[1000];
        int currentIndex = 0;
        int lineNumber = 0;

        // try-with-resources закриває файл автоматично; кодування UTF-8 задано явно
        try (BufferedReader fileReader = Files.newBufferedReader(Path.of(filePath), StandardCharsets.UTF_8)) {
            String currentLine;
            while ((currentLine = fileReader.readLine()) != null) {
                lineNumber++;
                // Видаляємо можливі невидимі символи та BOM
                currentLine = currentLine.replaceAll("^\\uFEFF", "").trim();
                if (currentLine.isEmpty()) {
                    continue;
                }
                Byte parsedValue;
                try {
                    parsedValue = Byte.valueOf(currentLine);
                } catch (NumberFormatException formatException) {
                    throw new IOException("рядок " + lineNumber + ": '" + currentLine + "' не є значенням Byte", formatException);
                }
                if (currentIndex == temporaryArray.length) {
                    temporaryArray = Arrays.copyOf(temporaryArray, temporaryArray.length * 2);
                }
                temporaryArray[currentIndex++] = parsedValue;
            }
        } catch (NoSuchFileException missingFile) {
            throw new UncheckedIOException("Файл не знайдено: " + filePath, missingFile);
        } catch (IOException ioException) {
            throw new UncheckedIOException("Не вдалося прочитати " + filePath + ": " + ioException.getMessage(), ioException);
        }

        Byte[] resultArray = new Byte[currentIndex];
        System.arraycopy(temporaryArray, 0, resultArray, 0, currentIndex);

        return resultArray;
    }

    /**
     * Зберігає масив об'єктів Byte у файл (UTF-8, одне значення в рядку).
     *
     * @param valueArray Масив об'єктів Byte.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(Byte[] valueArray, String filePath) {
        try (BufferedWriter fileWriter = Files.newBufferedWriter(Path.of(filePath), StandardCharsets.UTF_8)) {
            for (Byte valueElement : valueArray) {
                fileWriter.write(valueElement.toString());
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new UncheckedIOException("Не вдалося записати " + filePath, ioException);
        }
    }
}
