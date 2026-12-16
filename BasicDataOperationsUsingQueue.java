import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * Клас BasicDataOperationsUsingQueue реалізує роботу з чергою ArrayDeque для Byte.
 *
 * <p>Основні функції класу:</p>
 * <ul>
 *   <li>{@link #runDataProcessing()} - Запускає комплекс операцій з даними.</li>
 *   <li>{@link #findInQueue()} - Пошук значення в черзі Byte.</li>
 *   <li>{@link #locateMinMaxInQueue()} - Знаходить граничні значення в черзі.</li>
 *   <li>{@link #performQueueOperations()} - Виконує операції peek і poll з чергою.</li>
 * </ul>
 *
 */
public class BasicDataOperationsUsingQueue {
    private Byte valueToSearch;
    private Queue<Byte> valueQueue;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Byte
     */
    BasicDataOperationsUsingQueue(Byte valueToSearch, Byte[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueQueue = new ArrayDeque<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексну обробку даних з використанням черги.
     *
     * Метод виконує пошук і визначення граничних значень у черзі Byte,
     * а потім операції peek і poll.
     */
    public void runDataProcessing() {
        findInQueue();
        locateMinMaxInQueue();

        // зберігаємо до файлу відсортовані значення з ArrayDeque (з повторами);
        // черга зберігає порядок надходження, тому сортуємо копію її вмісту, а не саму чергу
        Byte[] sortedQueueValues = valueQueue.stream()
                .sorted()
                .toArray(Byte[]::new);
        DataFileHandler.writeArrayToFile(sortedQueueValues, BasicDataOperations.SORTED_FILE_PREFIX + ".queue.data");

        // Вилучення виконуємо після пошуку і запису файлу, щоб вони працювали з повним складом черги.
        performQueueOperations();
    }

    /**
     * Здійснює пошук конкретного значення в черзі Byte.
     */
    private void findInQueue() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в ArrayDeque<Byte>";
        // вимірюємо час пошуку в черзі
        long timeStart = System.nanoTime();

        // ArrayDeque зберігає елементи в порядку надходження, тому пошук лінійний, O(n):
        // anyMatch() перебирає елементи потоку від голови черги, доки предикат не поверне true.
        boolean elementExists = valueQueue.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в Queue.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в черзі Byte.
     */
    private void locateMinMaxInQueue() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // відстежуємо час пошуку граничних значень
        long timeStart = System.nanoTime();

        // min() і max() обходять усі елементи потоку черги і порівнюють їх через compareTo(); O(n).
        // В ArrayDeque голова черги - це перше надійшле значення, а не найменше.
        // Потік лише читає чергу, тому peek() і poll() далі працюють з повним її складом.
        Byte minValue = valueQueue.stream()
                .min(Byte::compareTo)
                .orElseThrow();
        Byte maxValue = valueQueue.stream()
                .max(Byte::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в ArrayDeque<Byte>");

        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    /**
     * Виконує операції peek і poll з чергою Byte.
     */
    private void performQueueOperations() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // peek() повертає голову черги (перше значення з файлу), не видаляючи її; O(1).
        Byte headElement = valueQueue.peek();
        System.out.println("Головний елемент черги (peek): " + headElement);

        // poll() видаляє голову черги; O(1). Новою головою стає наступне значення в порядку надходження.
        headElement = valueQueue.poll();
        System.out.println("Видалений елемент черги (poll): " + headElement);

        headElement = valueQueue.peek();
        System.out.println("Новий головний елемент черги: " + headElement);
    }
}
