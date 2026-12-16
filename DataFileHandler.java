import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Collectors;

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
        // try-with-resources закриває файл автоматично; кодування UTF-8 задано явно
        try (BufferedReader fileReader = Files.newBufferedReader(Path.of(filePath), StandardCharsets.UTF_8)) {
            return fileReader.lines()
                    // видаляємо можливі невидимі символи та BOM
                    .map(currentLine -> currentLine.replaceAll("^\\uFEFF", "").trim())
                    // пропускаємо порожні рядки
                    .filter(currentLine -> !currentLine.isEmpty())
                    // перетворюємо рядок на значення Byte
                    .map(Byte::valueOf)
                    // збираємо елементи потоку в масив
                    .toArray(Byte[]::new);
        } catch (NoSuchFileException missingFile) {
            throw new UncheckedIOException("Файл не знайдено: " + filePath, missingFile);
        } catch (IOException ioException) {
            throw new UncheckedIOException("Не вдалося прочитати " + filePath, ioException);
        } catch (NumberFormatException formatException) {
            // лямбда-вираз у map() не знає номера рядка, тому повідомляємо лише некоректне значення
            throw new IllegalArgumentException("Некоректні дані у файлі " + filePath + ": " + formatException.getMessage(), formatException);
        }
    }

    /**
     * Зберігає масив об'єктів Byte у файл (UTF-8, одне значення в рядку).
     *
     * @param valueArray Масив об'єктів Byte.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(Byte[] valueArray, String filePath) {
        try (BufferedWriter fileWriter = Files.newBufferedWriter(Path.of(filePath), StandardCharsets.UTF_8)) {
            // перетворюємо кожне значення на рядок і з'єднуємо рядки розділювачем
            String content = Arrays.stream(valueArray)
                    .map(String::valueOf)
                    .collect(Collectors.joining(System.lineSeparator()));

            fileWriter.write(content);
            // для порожнього масиву файл лишається порожнім
            if (valueArray.length > 0) {
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new UncheckedIOException("Не вдалося записати " + filePath, ioException);
        }
    }
}
