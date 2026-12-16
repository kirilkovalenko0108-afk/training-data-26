import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Клас BasicDataOperationsUsingSet реалізує операції з множиною HashSet для Byte.
 *
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataAnalysis()} - Запускає аналіз даних.</li>
 *   <li>{@link #findInSet()} - Пошук значення в множині Byte.</li>
 *   <li>{@link #locateMinMaxInSet()} - Знаходить мінімальне і максимальне значення в множині.</li>
 *   <li>{@link #analyzeDuplicates()} - Порівнює кількість вхідних значень і елементів множини.</li>
 * </ul>
 */
public class BasicDataOperationsUsingSet {
    Byte valueToSearch;
    int sourceValueCount;
    Set<Byte> valueSet;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Byte
     */
    BasicDataOperationsUsingSet(Byte valueToSearch, Byte[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.sourceValueCount = valueArray.length;
        this.valueSet = new HashSet<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексний аналіз даних з використанням множини HashSet.
     *
     * Метод виконує пошук, визначення граничних значень і аналіз повторів у множині Byte.
     */
    public void executeDataAnalysis() {
        findInSet();
        locateMinMaxInSet();
        analyzeDuplicates();

        // зберігаємо до файлу відсортовані унікальні значення з HashSet (без повторів)
        Byte[] sortedSetValues = valueSet.stream()
                .sorted()
                .toArray(Byte[]::new);
        DataFileHandler.writeArrayToFile(sortedSetValues, BasicDataOperations.SORTED_FILE_PREFIX + ".set.data");
    }

    /**
     * Здійснює пошук конкретного значення в множині Byte.
     */
    private void findInSet() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в HashSet<Byte>";
        long timeStart = System.nanoTime();

        // anyMatch() перебирає елементи потоку, доки предикат не поверне true.
        // Це лінійний пошук O(n), на відміну від contains(), який у HashSet
        // знаходить елемент за hashCode() у середньому за O(1).
        boolean elementExists = valueSet.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в HashSet");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в HashSet.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в множині Byte.
     */
    private void locateMinMaxInSet() {
        if (valueSet == null || valueSet.isEmpty()) {
            System.out.println("HashSet є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        // HashSet не гарантує порядку елементів, тому найменше і найбільше значення можуть лежати
        // будь-де. min() і max() обходять увесь потік і порівнюють елементи через compareTo(); O(n).
        // Множина не порожня, тому orElseThrow() не кидає виняток.
        Byte minValue = valueSet.stream()
                .min(Byte::compareTo)
                .orElseThrow();
        Byte maxValue = valueSet.stream()
                .max(Byte::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в HashSet<Byte>");

        System.out.println("Найменше значення в HashSet: " + minValue);
        System.out.println("Найбільше значення в HashSet: " + maxValue);
    }

    /**
     * Порівнює кількість вхідних значень і елементів множини: різниця — це відкинуті повтори.
     */
    private void analyzeDuplicates() {
        System.out.println("Кiлькiсть вхiдних значень: " + sourceValueCount);
        System.out.println("Кiлькiсть елементiв в HashSet: " + valueSet.size());
        System.out.println("Повторних входжень, вiдкинутих HashSet: " + (sourceValueCount - valueSet.size()));
    }
}
