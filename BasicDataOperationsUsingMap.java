import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Клас BasicDataOperationsUsingMap реалізує операції з колекціями типу Map для зберігання пар ключ-значення.
 *
 * <p>Ключ - record {@link Tomato} з характеристиками томату, значення - садівник (садівниця), який його вирощує.</p>
 *
 * <p>Операції, які виконуються для LinkedHashMap і Hashtable:</p>
 * <ul>
 *   <li>пошук за ключем;</li>
 *   <li>пошук за значенням (потік пар, filter() і findFirst() з результатом Optional);</li>
 *   <li>виведення пар ключ-значення на консоль до і після сортування;</li>
 *   <li>сортування за ключами;</li>
 *   <li>визначення найменшого й найбільшого ключа;</li>
 *   <li>додавання пари ключ-значення;</li>
 *   <li>видалення за ключем;</li>
 *   <li>видалення за значенням.</li>
 * </ul>
 */
public class BasicDataOperationsUsingMap {
    private static final Tomato KEY_TO_SEARCH_AND_DELETE = new Tomato("Черрі", 15);
    private static final Tomato KEY_TO_ADD = new Tomato("Юсупівський", 550);

    private static final String VALUE_TO_SEARCH_AND_DELETE = "Галина";
    private static final String VALUE_TO_ADD = "Леонід";

    private LinkedHashMap<Tomato, String> linkedHashMap;
    private Hashtable<Tomato, String> hashtable;

    /**
     * Прапорець: true, коли порядок пар LinkedHashMap збігається з порядком ключів (після sortLinkedHashMap()).
     * Лише тоді firstEntry() і lastEntry() повертають найменший і найбільший ключі.
     */
    private boolean linkedHashMapSorted = false;

    /**
     * Record Tomato зберігає характеристики томату: сорт (variety) і масу плоду в грамах (fruitWeight).
     *
     * <p>Record автоматично генерує:</p>
     * <ul>
     *   <li>приватні final поля variety і fruitWeight та канонічний конструктор;</li>
     *   <li>методи доступу variety() і fruitWeight();</li>
     *   <li>equals() і hashCode(), які враховують усі компоненти record (variety і fruitWeight).</li>
     * </ul>
     *
     * <p>Вручну реалізовано:</p>
     * <ul>
     *   <li>compareTo() - природний порядок: сорт за зростанням, потім маса плоду за спаданням;</li>
     *   <li>toString() - формат Tomato{variety='...', fruitWeight=...}, доповнений хеш-кодом.</li>
     * </ul>
     *
     * @param variety сорт томату, наприклад "Бичаче серце"
     * @param fruitWeight маса плоду, г
     */
    public record Tomato(String variety, Integer fruitWeight) implements Comparable<Tomato> {

        /**
         * Компактний конструктор перевіряє, що характеристики задані.
         * Завдяки цьому в compareTo() не потрібно окремо обробляти значення null.
         */
        public Tomato {
            Objects.requireNonNull(variety, "variety не може бути null");
            Objects.requireNonNull(fruitWeight, "fruitWeight не може бути null");
        }

        /**
         * Порівнює цей томат з іншим для визначення природного порядку сортування.
         *
         * <p>Критерій порівняння: сорт (variety) за зростанням, а для однакових сортів -
         * маса плоду (fruitWeight) за спаданням.</p>
         *
         * <p>Метод використовується:</p>
         * <ul>
         *   <li>Map.Entry.comparingByKey() - для сортування пар у sortLinkedHashMap() і sortHashtable();</li>
         *   <li>min() і max() потоку ключів - для визначення найменшого й найбільшого ключа.</li>
         * </ul>
         *
         * <p>Метод узгоджений з equals(): compareTo() повертає 0 тоді й лише тоді,
         * коли variety і fruitWeight однакові, тобто коли equals() повертає true.</p>
         *
         * @param other томат для порівняння
         * @return від'ємне число, якщо цей томат іде раніше за other; 0, якщо вони рівні;
         *         додатне число, якщо цей томат іде пізніше за other
         */
        @Override
        public int compareTo(Tomato other) {
            // Спочатку порівнюємо за сортом (за зростанням)
            int varietyComparison = this.variety.compareTo(other.variety);
            if (varietyComparison != 0) {
                return varietyComparison;
            }
            // Якщо сорти однакові, порівнюємо за масою плоду (за спаданням - other порівнюється з this)
            return other.fruitWeight.compareTo(this.fruitWeight);
        }

        /**
         * Повертає рядкове представлення томату.
         * Хеш-код додано, щоб у логах було видно, від чого залежить порядок елементів у Hashtable.
         *
         * @return рядок у форматі Tomato{variety='...', fruitWeight=..., hashCode=...}
         */
        @Override
        public String toString() {
            return "Tomato{variety='" + variety + "', fruitWeight=" + fruitWeight + ", hashCode=" + hashCode() + "}";
        }
    }

    /**
     * Конструктор, який ініціалізує об'єкт готовими даними.
     *
     * @param linkedHashMap LinkedHashMap з початковими даними (ключ: Tomato, значення: садівник)
     * @param hashtable Hashtable з початковими даними (ключ: Tomato, значення: садівник)
     */
    BasicDataOperationsUsingMap(LinkedHashMap<Tomato, String> linkedHashMap, Hashtable<Tomato, String> hashtable) {
        this.linkedHashMap = linkedHashMap;
        this.hashtable = hashtable;
    }

    /**
     * Виконує комплекс операцій з LinkedHashMap і Hashtable: пошук, виведення, сортування, додавання, видалення.
     */
    public void executeDataOperations() {
        // Спочатку працюємо з LinkedHashMap
        System.out.println("========= Операції з LinkedHashMap =========");
        System.out.println("Початковий розмір LinkedHashMap: " + linkedHashMap.size());

        // Пошук до сортування
        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        printLinkedHashMap();
        sortLinkedHashMap();
        printLinkedHashMap();

        // Пошук після сортування
        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        addEntryToLinkedHashMap();

        removeByKeyFromLinkedHashMap();
        removeByValueFromLinkedHashMap();

        System.out.println("Кінцевий розмір LinkedHashMap: " + linkedHashMap.size());

        // Потім обробляємо Hashtable
        System.out.println("\n\n========= Операції з Hashtable =========");
        System.out.println("Початковий розмір Hashtable: " + hashtable.size());

        // Пошук до сортування
        findByKeyInHashtable();
        findByValueInHashtable();
        findMinMaxKeyInHashtable();

        printHashtable();
        sortHashtable();
        printHashtable();

        // Пошук після сортування
        findByKeyInHashtable();
        findByValueInHashtable();
        findMinMaxKeyInHashtable();

        addEntryToHashtable();

        removeByKeyFromHashtable();
        removeByValueFromHashtable();

        System.out.println("Кінцевий розмір Hashtable: " + hashtable.size());
    }

    // ===== Методи для LinkedHashMap =====

    /**
     * Виводить вміст LinkedHashMap.
     * LinkedHashMap зберігає порядок додавання пар: до сортування він залежить від порядку обходу Map.of(),
     * після сортування збігається з порядком ключів.
     */
    private void printLinkedHashMap() {
        System.out.println("\n=== Пари ключ-значення в LinkedHashMap ===");
        long timeStart = System.nanoTime();

        linkedHashMap.entrySet().forEach(entry ->
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue()));

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в LinkedHashMap");
    }

    /**
     * Сортує LinkedHashMap за ключами.
     * Сортує потік пар за ключами (Tomato.compareTo()) через Map.Entry.comparingByKey()
     * і перезаписує linkedHashMap новою LinkedHashMap, заповненою у відсортованому порядку.
     *
     * <p>Нова LinkedHashMap запам'ятовує порядок додавання, тому після сортування пари
     * виводяться в порядку ключів, а firstEntry() і lastEntry() повертають найменший і найбільший ключі.</p>
     */
    private void sortLinkedHashMap() {
        long timeStart = System.nanoTime();

        // 1) entrySet().stream() - перетворюємо пари ключ-значення в потік
        // 2) sorted(Map.Entry.comparingByKey()) - сортуємо за ключами: Tomato.compareTo()
        // 3) collect(Collectors.toMap(...)) - збираємо відсортовані пари в нову LinkedHashMap:
        //    - Map.Entry::getKey - екстрактор ключа
        //    - Map.Entry::getValue - екстрактор значення
        //    - (e1, e2) -> e1 - функція злиття для однакових ключів (береться перше значення)
        //    - LinkedHashMap::new - конструктор Map, у яку збирається результат
        linkedHashMap = linkedHashMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        linkedHashMapSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування LinkedHashMap за ключами");
    }

    /**
     * Здійснює пошук елемента за ключем в LinkedHashMap.
     * Використовує Tomato.hashCode() для вибору кошика та Tomato.equals() для порівняння ключів.
     */
    void findByKeyInLinkedHashMap() {
        long timeStart = System.nanoTime();

        boolean found = linkedHashMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в LinkedHashMap");

        if (found) {
            String value = linkedHashMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Садівник: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в LinkedHashMap.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в LinkedHashMap.
     * Перебирає потік пар і повертає першу пару із заданим значенням в Optional.
     */
    void findByValueInLinkedHashMap() {
        long timeStart = System.nanoTime();

        // filter() залишає пари із заданим значенням, findFirst() повертає першу з них
        Optional<Map.Entry<Tomato, String>> foundEntry = linkedHashMap.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .findFirst();

        PerformanceTracker.displayOperationTime(timeStart, "пошук за значенням в LinkedHashMap");

        foundEntry.ifPresentOrElse(
                entry -> System.out.println("Садівник '" + VALUE_TO_SEARCH_AND_DELETE
                        + "' знайдений. Томат: " + entry.getKey()),
                () -> System.out.println("Садівник '" + VALUE_TO_SEARCH_AND_DELETE
                        + "' відсутній в LinkedHashMap."));
    }

    /**
     * Визначає найменший і найбільший ключі в LinkedHashMap.
     * До сортування порядок додавання не пов'язаний з compareTo(), тому потрібен перебір - O(n).
     * Після сортування LinkedHashMap (SequencedMap) зберігає пари в порядку ключів,
     * тому перший і останній записи - це найменший і найбільший ключі - O(1).
     */
    void findMinMaxKeyInLinkedHashMap() {
        if (linkedHashMap.isEmpty()) {
            System.out.println("LinkedHashMap порожня: ключів немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Tomato minKey;
        Tomato maxKey;
        if (linkedHashMapSorted) {
            // Порядок додавання збігається з порядком ключів - перебір не потрібен
            minKey = linkedHashMap.firstEntry().getKey();
            maxKey = linkedHashMap.lastEntry().getKey();
        } else {
            // Порядок додавання не пов'язаний з compareTo() - потрібен перебір
            minKey = linkedHashMap.keySet().stream().min(Tomato::compareTo).orElseThrow();
            maxKey = linkedHashMap.keySet().stream().max(Tomato::compareTo).orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в LinkedHashMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до LinkedHashMap.
     * Новий ключ додається в кінець, тому порядок ключів порушується і прапорець скидається.
     */
    void addEntryToLinkedHashMap() {
        long timeStart = System.nanoTime();

        linkedHashMap.put(KEY_TO_ADD, VALUE_TO_ADD);
        linkedHashMapSorted = false;

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до LinkedHashMap");

        System.out.println("Додано новий запис: томат='" + KEY_TO_ADD + "', садівник='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з LinkedHashMap за ключем.
     */
    void removeByKeyFromLinkedHashMap() {
        long timeStart = System.nanoTime();

        String removedValue = linkedHashMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з LinkedHashMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Садівник був: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з LinkedHashMap за значенням.
     * Ключі спочатку збираються в список: виклик remove() під час обходу потоку entrySet()
     * спричинив би ConcurrentModificationException.
     */
    void removeByValueFromLinkedHashMap() {
        long timeStart = System.nanoTime();

        // спочатку збираємо ключі пар із заданим значенням у список,
        // потім видаляємо їх: змінювати Map під час обходу її потоку не можна
        List<Tomato> keysToRemove = linkedHashMap.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .map(Map.Entry::getKey)
                .toList();

        keysToRemove.forEach(linkedHashMap::remove);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з LinkedHashMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів із садівником '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    // ===== Методи для Hashtable =====

    /**
     * Виводить вміст Hashtable.
     * Hashtable не гарантує жодного порядку елементів: він залежить від hashCode() ключів.
     */
    private void printHashtable() {
        System.out.println("\n=== Пари ключ-значення в Hashtable ===");
        long timeStart = System.nanoTime();

        hashtable.entrySet().forEach(entry ->
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue()));

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в Hashtable");
    }

    /**
     * Сортує Hashtable за ключами.
     * Сортує потік пар за ключами (Tomato.compareTo()) через Map.Entry.comparingByKey()
     * і перезаписує hashtable новою Hashtable, заповненою у відсортованому порядку.
     *
     * <p>Увага: Hashtable не зберігає порядок додавання, тому після сортування пари
     * не стають упорядкованими за ключами. Зберегти відсортований порядок може LinkedHashMap.</p>
     */
    private void sortHashtable() {
        long timeStart = System.nanoTime();

        // 1) entrySet().stream() - перетворюємо пари ключ-значення в потік
        // 2) sorted(Map.Entry.comparingByKey()) - сортуємо за ключами: Tomato.compareTo()
        // 3) collect(Collectors.toMap(...)) - збираємо відсортовані пари в нову Hashtable:
        //    - Map.Entry::getKey - екстрактор ключа
        //    - Map.Entry::getValue - екстрактор значення
        //    - (e1, e2) -> e1 - функція злиття для однакових ключів (береться перше значення)
        //    - Hashtable::new - конструктор Map, у яку збирається результат
        hashtable = hashtable.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        Hashtable::new
                ));

        PerformanceTracker.displayOperationTime(timeStart, "сортування Hashtable за ключами");
    }

    /**
     * Здійснює пошук елемента за ключем в Hashtable.
     * Використовує Tomato.hashCode() для вибору кошика та Tomato.equals() для порівняння ключів.
     */
    void findByKeyInHashtable() {
        long timeStart = System.nanoTime();

        boolean found = hashtable.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в Hashtable");

        if (found) {
            String value = hashtable.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Садівник: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в Hashtable.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в Hashtable.
     * Перебирає потік пар і повертає першу пару із заданим значенням в Optional.
     */
    void findByValueInHashtable() {
        long timeStart = System.nanoTime();

        // filter() залишає пари із заданим значенням, findFirst() повертає першу з них
        Optional<Map.Entry<Tomato, String>> foundEntry = hashtable.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .findFirst();

        PerformanceTracker.displayOperationTime(timeStart, "пошук за значенням в Hashtable");

        foundEntry.ifPresentOrElse(
                entry -> System.out.println("Садівник '" + VALUE_TO_SEARCH_AND_DELETE
                        + "' знайдений. Томат: " + entry.getKey()),
                () -> System.out.println("Садівник '" + VALUE_TO_SEARCH_AND_DELETE
                        + "' відсутній в Hashtable."));
    }

    /**
     * Визначає найменший і найбільший ключі в Hashtable.
     * Hashtable не зберігає порядок ключів, тому потрібен перебір усіх ключів - O(n),
     * і сортування Hashtable цього не змінює.
     */
    void findMinMaxKeyInHashtable() {
        if (hashtable.isEmpty()) {
            System.out.println("Hashtable порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Tomato minKey = hashtable.keySet().stream().min(Tomato::compareTo).orElseThrow();
        Tomato maxKey = hashtable.keySet().stream().max(Tomato::compareTo).orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в Hashtable");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до Hashtable.
     */
    void addEntryToHashtable() {
        long timeStart = System.nanoTime();

        hashtable.put(KEY_TO_ADD, VALUE_TO_ADD);

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до Hashtable");

        System.out.println("Додано новий запис: томат='" + KEY_TO_ADD + "', садівник='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з Hashtable за ключем.
     */
    void removeByKeyFromHashtable() {
        long timeStart = System.nanoTime();

        String removedValue = hashtable.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з Hashtable");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Садівник був: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з Hashtable за значенням.
     * Ключі спочатку збираються в список: виклик remove() під час обходу потоку entrySet()
     * спричинив би ConcurrentModificationException.
     */
    void removeByValueFromHashtable() {
        long timeStart = System.nanoTime();

        // спочатку збираємо ключі пар із заданим значенням у список,
        // потім видаляємо їх: змінювати Map під час обходу її потоку не можна
        List<Tomato> keysToRemove = hashtable.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .map(Map.Entry::getKey)
                .toList();

        keysToRemove.forEach(hashtable::remove);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з Hashtable");

        System.out.println("Видалено " + keysToRemove.size() + " записів із садівником '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    /**
     * Головний метод для запуску програми.
     */
    public static void main(String[] args) {
        // Початкові дані (ключ: Tomato, значення: садівник або садівниця).
        // Map.of() створює незмінну Map, тому з неї створюються копії, які можна змінювати.
        Map<Tomato, String> tomatoes = Map.of(
            new Tomato("Бичаче серце", 450), "Галина",
            new Tomato("Де Барао", 70), "Степан",
            new Tomato("Черрі", 20), "Лариса",
            new Tomato("Бичаче серце", 380), "Микола",
            new Tomato("Рожевий мед", 600), "Галина",
            new Tomato("Санька", 90), "Віталій",
            new Tomato("Черрі", 15), "Надія",
            new Tomato("Чорний принц", 250), "Євген",
            new Tomato("Волове вухо", 520), "Оксана",
            new Tomato("Де Барао", 85), "Яна"
        );

        LinkedHashMap<Tomato, String> linkedHashMap = new LinkedHashMap<>(tomatoes);
        Hashtable<Tomato, String> hashtable = new Hashtable<>(tomatoes);

        // Створюємо об'єкт і виконуємо операції
        BasicDataOperationsUsingMap operations = new BasicDataOperationsUsingMap(linkedHashMap, hashtable);
        operations.executeDataOperations();
    }
}
