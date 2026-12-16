/** Координатор точного пошуку значення Byte та вибірки значень, менших за поріг. */
public class BasicDataOperations {
    static final String PATH_TO_DATA_FILE = "list/byte.data";
    static final String SORTED_FILE_PREFIX = "list/Byte.sorted";
    static final String SELECTION_FILE_PREFIX = "list/Byte.selection";

    public static void main(String[] args) {
        if (args.length != 2 && args.length != 3) {
            System.err.println("Використання: java BasicDataOperations <значення> <поріг> [файл-даних]");
            System.err.println("Приклад: java BasicDataOperations \"-16\" \"0\"");
            System.exit(1);
            return;
        }
        Byte searched;
        Byte threshold;
        try {
            // Byte.valueOf приймає лише цілі числа від -128 до 127, інакше кидає NumberFormatException
            searched = Byte.valueOf(args[0].trim());
            threshold = Byte.valueOf(args[1].trim());
        } catch (NumberFormatException exception) {
            System.err.println("Некоректні аргументи: очікується ціле число від "
                    + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE + " (" + exception.getMessage() + ")");
            System.exit(1);
            return;
        }

        String file = args.length == 3 ? args[2] : PATH_TO_DATA_FILE;
        try {
            Byte[] values = DataFileHandler.loadArrayFromFile(file);
            System.out.println("Точне значення для пошуку: " + searched);
            System.out.println("Поріг вибірки даних: " + threshold);
            System.out.println("Завантажено значень: " + values.length);
            System.out.println("LIST");
            new BasicDataOperationsUsingList(searched, values).executeDataOperations(threshold);
            System.out.println("SET");
            new BasicDataOperationsUsingSet(searched, values).executeDataAnalysis();
            System.out.println("QUEUE");
            new BasicDataOperationsUsingQueue(searched, values).runDataProcessing();
        } catch (Exception exception) {
            System.err.println("Помилка обробки даних: " + exception.getMessage());
            System.exit(1);
        }
    }
}
