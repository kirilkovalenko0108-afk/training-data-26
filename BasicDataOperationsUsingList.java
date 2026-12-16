import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/**
 * Клас BasicDataOperationsUsingList реалізує операції з масивом Byte[] і колекцією ArrayList для даних Byte.
 *
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataOperations(Byte)} - Виконує комплекс операцій з даними.</li>
 *   <li>{@link #performArraySorting()} - Упорядковує масив елементів Byte.</li>
 *   <li>{@link #findInArray()} - Здійснює пошук елемента в масиві Byte.</li>
 *   <li>{@link #locateMinMaxInArray()} - Визначає найменше і найбільше значення в масиві.</li>
 *   <li>{@link #sortList()} - Сортує колекцію ArrayList з Byte.</li>
 *   <li>{@link #findInList()} - Пошук конкретного значення в списку.</li>
 *   <li>{@link #locateMinMaxInList()} - Пошук мінімального і максимального значення в списку.</li>
 * </ul>
 */
public class BasicDataOperationsUsingList {
    private boolean listSorted = false;
    private boolean arraySorted = false;
    private Byte valueToSearch;
    private Byte[] valueArray;
    private List<Byte> valueList;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Byte
     */
    BasicDataOperationsUsingList(Byte valueToSearch, Byte[] valueArray) {
        this.valueToSearch = valueToSearch;
        // копія, щоб сортування масиву не змінювало вхідні дані, які отримують Set і Queue
        this.valueArray = valueArray.clone();
        this.valueList = new ArrayList<>(Arrays.asList(valueArray));
    }

    /**
     * Виконує комплексні операції з структурами даних.
     *
     * Метод працює з масивом і списком об'єктів Byte,
     * здійснює вибірку даних, сортування та пошукові операції.
     *
     * @param threshold Поріг вибірки даних: відбираються значення, менші за нього
     */
    public void executeDataOperations(Byte threshold) {
        // спочатку працюємо з колекцією List
        System.out.println("List: до сортування");
        analyzeCondition(valueList, listSorted, threshold);
        findInList();
        locateMinMaxInList();

        sortList();
        System.out.println("List: після сортування");
        analyzeCondition(valueList, listSorted, threshold);

        findInList();
        locateMinMaxInList();

        // потім обробляємо масив значень Byte
        System.out.println("Масив: до сортування");
        analyzeCondition(valueArray, arraySorted, threshold);
        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        System.out.println("Масив: після сортування");
        analyzeCondition(valueArray, arraySorted, threshold);

        findInArray();
        locateMinMaxInArray();

        // зберігаємо до окремого файлу відсортований вміст ArrayList
        DataFileHandler.writeArrayToFile(valueList.toArray(new Byte[0]), BasicDataOperations.SORTED_FILE_PREFIX + ".list.data");
    }

    /**
     * Упорядковує масив об'єктів Byte за зростанням.
     * Фіксує та виводить тривалість операції сортування в наносекундах.
     */
    void performArraySorting() {
        long timeStart = System.nanoTime();

        Arrays.sort(valueArray);
        arraySorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву Byte[]");
    }

    /**
     * Здійснює пошук конкретного значення в масиві Byte.
     */
    void findInArray() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в масивi Byte[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (arraySorted) {
            position = Arrays.binarySearch(valueArray, valueToSearch);
        } else {
            for (int i = 0; i < valueArray.length; i++) {
                if (valueArray[i].compareTo(valueToSearch) == 0) {
                    position = i;
                    break;
                }
            }
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві Byte.
     */
    void locateMinMaxInArray() {
        if (valueArray == null || valueArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмального i максимального значення в масивi Byte[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Byte minValue = valueArray[0];
        Byte maxValue = valueArray[0];

        if (arraySorted) {
            // у відсортованому масиві граничні значення лежать на його кінцях
            maxValue = valueArray[valueArray.length - 1];
        } else {
            for (Byte currentValue : valueArray) {
                if (currentValue.compareTo(minValue) < 0) {
                    minValue = currentValue;
                }
                if (currentValue.compareTo(maxValue) > 0) {
                    maxValue = currentValue;
                }
            }
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Шукає конкретне значення Byte в колекції ArrayList.
     */
    void findInList() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в ArrayList<Byte>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (listSorted) {
            position = Collections.binarySearch(valueList, valueToSearch);
        } else {
            int index = 0;
            for (Byte value : valueList) {
                if (value.compareTo(valueToSearch) == 0) {
                    position = index;
                    break;
                }
                index++;
            }
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в ArrayList за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в ArrayList.");
        }
    }

    /**
     * Визначає найменше і найбільше значення в колекції ArrayList зі значеннями Byte.
     */
    void locateMinMaxInList() {
        if (valueList == null || valueList.isEmpty()) {
            System.out.println("Колекція ArrayList є пустою або не ініціалізованою.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмального i максимального значення в ArrayList<Byte>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Byte minValue;
        Byte maxValue;

        if (listSorted) {
            // у відсортованому списку граничні значення лежать на його кінцях
            minValue = valueList.get(0);
            maxValue = valueList.get(valueList.size() - 1);
        } else {
            minValue = Collections.min(valueList);
            maxValue = Collections.max(valueList);
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    /**
     * Упорядковує колекцію List з об'єктами Byte за зростанням.
     * Відстежує та виводить час виконання операції сортування.
     */
    void sortList() {
        long timeStart = System.nanoTime();

        Collections.sort(valueList);
        listSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування ArrayList<Byte>");
    }

    // BEGIN CONDITION
    /** Вибірка значень, менших за поріг; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(Byte[] values, boolean sorted, Byte threshold) {
        if (threshold == null) throw new IllegalArgumentException("Поріг не задано");
        String conditionDescription = "значення, менші за " + threshold;
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("Масив: вибірка даних " + phase + ". Умова: " + conditionDescription);
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "вибірка даних: масив Byte[], " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        Byte[] matches = null;
        int count = 0;
        int inspected = -1; // -1: межу знайдено бінарним пошуком, перегляду елементів не було
        if (sorted) {
            // Масив упорядкований за зростанням: значення, менші за поріг, займають проміжок [0; перше входження threshold).
            int index = Arrays.binarySearch(values, threshold);
            if (index >= 0) {
                // binarySearch() повертає будь-яке з входжень межі - зсуваємось до першого
                while (index > 0 && values[index - 1].compareTo(threshold) == 0) index--;
                // копіюємо проміжок одним викликом, без перевірки кожного елемента
                matches = Arrays.copyOfRange(values, 0, index);
                count = matches.length;
            }
        }
        if (matches == null) {
            // Межі немає в даних або дані невпорядковані: реалізація з роботи №2.
            Byte[] buffer = new Byte[values.length];
            inspected = 0;
            for (int i = 0; i < values.length; i++) {
                Byte value = values[i];
                inspected++;
                if (value.compareTo(threshold) < 0) {
                    buffer[count++] = value;
                } else if (sorted) {
                    break; // у впорядкованих даних усі наступні значення ще більші
                }
            }
            matches = Arrays.copyOf(buffer, count);
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        // Запис у файл і друк не входять у виміряний час вибірки.
        DataFileHandler.writeArrayToFile(matches,
                BasicDataOperations.SELECTION_FILE_PREFIX + ".array." + (sorted ? "after" : "before") + ".data");
        if (inspected < 0) {
            System.out.println("Межі вибірки знайдено методом Arrays.binarySearch()");
        } else {
            System.out.println("Переглянуто елементів: " + inspected);
        }
        System.out.println("У масиві знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }

    /** Вибірка значень, менших за поріг; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(List<Byte> values, boolean sorted, Byte threshold) {
        if (threshold == null) throw new IllegalArgumentException("Поріг не задано");
        String conditionDescription = "значення, менші за " + threshold;
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("List: вибірка даних " + phase + ". Умова: " + conditionDescription);
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "вибірка даних: ArrayList<Byte>, " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        List<Byte> matches = null;
        int count = 0;
        int inspected = -1; // -1: межу знайдено бінарним пошуком, перегляду елементів не було
        if (sorted) {
            // Список упорядкований за зростанням: значення, менші за поріг, займають проміжок [0; перше входження threshold).
            int index = Collections.binarySearch(values, threshold);
            if (index >= 0) {
                // binarySearch() повертає будь-яке з входжень межі - зсуваємось до першого
                while (index > 0 && values.get(index - 1).compareTo(threshold) == 0) index--;
                // копіюємо проміжок одним викликом, без перевірки кожного елемента
                matches = new ArrayList<>(values.subList(0, index));
                count = matches.size();
            }
        }
        if (matches == null) {
            // Межі немає в даних або дані невпорядковані: реалізація з роботи №2.
            matches = new ArrayList<>();
            inspected = 0;
            // ListIterator обходить список послідовно без повторних get(i)
            ListIterator<Byte> cursor = values.listIterator();
            while (cursor.hasNext()) {
                Byte value = cursor.next();
                inspected++;
                if (value.compareTo(threshold) < 0) {
                    matches.add(value);
                } else if (sorted) {
                    break; // у впорядкованих даних усі наступні значення ще більші
                }
            }
            count = matches.size();
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        // Запис у файл і друк не входять у виміряний час вибірки.
        DataFileHandler.writeArrayToFile(matches.toArray(new Byte[0]),
                BasicDataOperations.SELECTION_FILE_PREFIX + ".list." + (sorted ? "after" : "before") + ".data");
        if (inspected < 0) {
            System.out.println("Межі вибірки знайдено методом Collections.binarySearch()");
        } else {
            System.out.println("Переглянуто елементів: " + inspected);
        }
        System.out.println("У List знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }
    // END CONDITION
}
