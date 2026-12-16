Навчальний проєкт з прикладами виконання практичних робіт з дисципліни "Програмування мовою Java":

- [Головна сторінка](https://github.com/chdbc-samples/training-data-26)


# Практична робота №3 «Робота з Map в Java» з дисципліни "Програмування мовою Java"

Варіант 9, Коваленко Кіріл Володимирович, група КІ-26.

## Завдання

```text
Назва record-класу рослини: Tomato (томат)
Характеристики рослини: сорт (String variety), маса плоду, г (Integer fruitWeight)

Сортування:
- сорт - за зростанням
- маса плоду - за спаданням

Map<рослина, садівник (садівниця)>:
  Tomato{variety='Бичаче серце', fruitWeight=450} -> Галина
  Tomato{variety='Де Барао', fruitWeight=70} -> Степан
  Tomato{variety='Черрі', fruitWeight=20} -> Лариса
  Tomato{variety='Бичаче серце', fruitWeight=380} -> Микола
  Tomato{variety='Рожевий мед', fruitWeight=600} -> Галина
  Tomato{variety='Санька', fruitWeight=90} -> Віталій
  Tomato{variety='Черрі', fruitWeight=15} -> Надія
  Tomato{variety='Чорний принц', fruitWeight=250} -> Євген
  Tomato{variety='Волове вухо', fruitWeight=520} -> Оксана
  Tomato{variety='Де Барао', fruitWeight=85} -> Яна

Ключ/значення для додавання: Tomato{variety='Юсупівський', fruitWeight=550} -> Леонід
Ключ для пошуку і видалення: Tomato{variety='Черрі', fruitWeight=15}
Значення для пошуку і видалення: Галина
Порівняти продуктивність: LinkedHashMap з Hashtable
```

## Як запустити

Скомпілювати й виконати з кореня репозиторію (Windows PowerShell 7):

```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8

javac *.java
java BasicDataOperationsUsingMap
```

## Логи виконання

```
java BasicDataOperationsUsingMap
========= Операції з LinkedHashMap =========
Початковий розмір LinkedHashMap: 10

========= Тривалість операції 'пошук за ключем в LinkedHashMap': 5173600 нс =========
Елемент з ключем 'Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159}' знайдено. Садівник: Надія

========= Тривалість операції 'бінарний пошук за значенням в LinkedHashMap': 301700 нс =========
Садівник 'Галина' знайдений. Томат: Tomato{variety='Рожевий мед', fruitWeight=600, hashCode=41992583}

========= Тривалість операції 'визначення найменшого й найбільшого ключа в LinkedHashMap': 182600 нс =========
Найменший ключ: Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281}, найбільший ключ: Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789}

=== Пари ключ-значення в LinkedHashMap ===
  Tomato{variety='Де Барао', fruitWeight=85, hashCode=2006186213} -> Яна
  Tomato{variety='Бичаче серце', fruitWeight=380, hashCode=2103894211} -> Микола
  Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789} -> Євген
  Tomato{variety='Черрі', fruitWeight=20, hashCode=1396141164} -> Лариса
  Tomato{variety='Рожевий мед', fruitWeight=600, hashCode=41992583} -> Галина
  Tomato{variety='Санька', fruitWeight=90, hashCode=-844904698} -> Віталій
  Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281} -> Галина
  Tomato{variety='Волове вухо', fruitWeight=520, hashCode=792826960} -> Оксана
  Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159} -> Надія
  Tomato{variety='Де Барао', fruitWeight=70, hashCode=2006186198} -> Степан

========= Тривалість операції 'виведення пар ключ-значення в LinkedHashMap': 569200 нс =========

========= Тривалість операції 'сортування LinkedHashMap за ключами': 228200 нс =========

=== Пари ключ-значення в LinkedHashMap ===
  Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281} -> Галина
  Tomato{variety='Бичаче серце', fruitWeight=380, hashCode=2103894211} -> Микола
  Tomato{variety='Волове вухо', fruitWeight=520, hashCode=792826960} -> Оксана
  Tomato{variety='Де Барао', fruitWeight=85, hashCode=2006186213} -> Яна
  Tomato{variety='Де Барао', fruitWeight=70, hashCode=2006186198} -> Степан
  Tomato{variety='Рожевий мед', fruitWeight=600, hashCode=41992583} -> Галина
  Tomato{variety='Санька', fruitWeight=90, hashCode=-844904698} -> Віталій
  Tomato{variety='Черрі', fruitWeight=20, hashCode=1396141164} -> Лариса
  Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159} -> Надія
  Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789} -> Євген

========= Тривалість операції 'виведення пар ключ-значення в LinkedHashMap': 675700 нс =========

========= Тривалість операції 'пошук за ключем в LinkedHashMap': 23200 нс =========
Елемент з ключем 'Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159}' знайдено. Садівник: Надія

========= Тривалість операції 'бінарний пошук за значенням в LinkedHashMap': 38100 нс =========
Садівник 'Галина' знайдений. Томат: Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281}

========= Тривалість операції 'визначення найменшого й найбільшого ключа в LinkedHashMap': 796400 нс =========
Найменший ключ: Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281}, найбільший ключ: Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789}

========= Тривалість операції 'додавання запису до LinkedHashMap': 23100 нс =========
Додано новий запис: томат='Tomato{variety='Юсупівський', fruitWeight=550, hashCode=100785025}', садівник='Леонід'

========= Тривалість операції 'видалення за ключем з LinkedHashMap': 24300 нс =========
Видалено запис з ключем 'Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159}'. Садівник був: Надія

========= Тривалість операції 'видалення за значенням з LinkedHashMap': 20700 нс =========
Видалено 2 записів із садівником 'Галина'
Кінцевий розмір LinkedHashMap: 8


========= Операції з Hashtable =========
Початковий розмір Hashtable: 10

========= Тривалість операції 'пошук за ключем в Hashtable': 17300 нс =========
Елемент з ключем 'Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159}' знайдено. Садівник: Надія

========= Тривалість операції 'бінарний пошук за значенням в Hashtable': 392800 нс =========
Садівник 'Галина' знайдений. Томат: Tomato{variety='Рожевий мед', fruitWeight=600, hashCode=41992583}

========= Тривалість операції 'визначення найменшого й найбільшого ключа в Hashtable': 276900 нс =========
Найменший ключ: Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281}, найбільший ключ: Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789}

=== Пари ключ-значення в Hashtable ===
  Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159} -> Надія
  Tomato{variety='Де Барао', fruitWeight=70, hashCode=2006186198} -> Степан
  Tomato{variety='Де Барао', fruitWeight=85, hashCode=2006186213} -> Яна
  Tomato{variety='Бичаче серце', fruitWeight=380, hashCode=2103894211} -> Микола
  Tomato{variety='Санька', fruitWeight=90, hashCode=-844904698} -> Віталій
  Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789} -> Євген
  Tomato{variety='Черрі', fruitWeight=20, hashCode=1396141164} -> Лариса
  Tomato{variety='Рожевий мед', fruitWeight=600, hashCode=41992583} -> Галина
  Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281} -> Галина
  Tomato{variety='Волове вухо', fruitWeight=520, hashCode=792826960} -> Оксана

========= Тривалість операції 'виведення пар ключ-значення в Hashtable': 550700 нс =========

========= Тривалість операції 'сортування Hashtable за ключами': 88100 нс =========

=== Пари ключ-значення в Hashtable ===
  Tomato{variety='Де Барао', fruitWeight=70, hashCode=2006186198} -> Степан
  Tomato{variety='Черрі', fruitWeight=20, hashCode=1396141164} -> Лариса
  Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159} -> Надія
  Tomato{variety='Де Барао', fruitWeight=85, hashCode=2006186213} -> Яна
  Tomato{variety='Рожевий мед', fruitWeight=600, hashCode=41992583} -> Галина
  Tomato{variety='Волове вухо', fruitWeight=520, hashCode=792826960} -> Оксана
  Tomato{variety='Санька', fruitWeight=90, hashCode=-844904698} -> Віталій
  Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281} -> Галина
  Tomato{variety='Бичаче серце', fruitWeight=380, hashCode=2103894211} -> Микола
  Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789} -> Євген

========= Тривалість операції 'виведення пар ключ-значення в Hashtable': 395400 нс =========

========= Тривалість операції 'пошук за ключем в Hashtable': 14200 нс =========
Елемент з ключем 'Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159}' знайдено. Садівник: Надія

========= Тривалість операції 'бінарний пошук за значенням в Hashtable': 30600 нс =========
Садівник 'Галина' знайдений. Томат: Tomato{variety='Рожевий мед', fruitWeight=600, hashCode=41992583}

========= Тривалість операції 'визначення найменшого й найбільшого ключа в Hashtable': 15600 нс =========
Найменший ключ: Tomato{variety='Бичаче серце', fruitWeight=450, hashCode=2103894281}, найбільший ключ: Tomato{variety='Чорний принц', fruitWeight=250, hashCode=1828514789}

========= Тривалість операції 'додавання запису до Hashtable': 10600 нс =========
Додано новий запис: томат='Tomato{variety='Юсупівський', fruitWeight=550, hashCode=100785025}', садівник='Леонід'

========= Тривалість операції 'видалення за ключем з Hashtable': 16300 нс =========
Видалено запис з ключем 'Tomato{variety='Черрі', fruitWeight=15, hashCode=1396141159}'. Садівник був: Надія

========= Тривалість операції 'видалення за значенням з Hashtable': 25500 нс =========
Видалено 2 записів із садівником 'Галина'
Кінцевий розмір Hashtable: 8
```
