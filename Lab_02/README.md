# Лабораторна робота № 2

## Тема: Objects, equals

### Мета роботи

Ознайомитися з принципами порівняння об'єктів у Java,
реалізацією методів equals() та hashCode(), серіалізацією
та десеріалізацією об'єктів у форматі JSON.

## Завдання 2.2

- Створити клас Student із декількома полями.
- Реалізувати метод equals().
- Створити екземпляр класу Student.
- Конвертувати об'єкт у JSON.
- Конвертувати JSON назад в об'єкт.
- Порівняти початковий та відновлений об'єкти.
- Виконати тестування за допомогою EqualsVerifier.

## Використані технології

- Java 17
- Visual Studio Code
- Git Bash
- Gson 2.11.0
- EqualsVerifier 3.15.6
- Byte Buddy 1.14.11
- Objenesis 3.3
- Git та GitHub

## Структура проєкту

| Файл | Призначення |
|---|---|
| Student.java | Клас Student, методи equals(), hashCode(), toString() |
| Main.java | Серіалізація, десеріалізація та порівняння об'єктів |
| MainTest.java | 12 автоматизованих тестів |
| StudentEqualsTest.java | Перевірка за допомогою EqualsVerifier |
| README.md | Опис проєкту |
| Report_Lab2.pdf | Звіт лабораторної роботи |

## Підключення бібліотек

Виконати в Git Bash у каталозі Lab_02:

```bash
mkdir -p lib out

curl -fL https://repo.maven.apache.org/maven2/com/google/code/gson/gson/2.11.0/gson-2.11.0.jar -o lib/gson-2.11.0.jar

curl -fL https://repo.maven.apache.org/maven2/nl/jqno/equalsverifier/equalsverifier/3.15.6/equalsverifier-3.15.6.jar -o lib/equalsverifier-3.15.6.jar

curl -fL https://repo.maven.apache.org/maven2/net/bytebuddy/byte-buddy/1.14.11/byte-buddy-1.14.11.jar -o lib/byte-buddy-1.14.11.jar

curl -fL https://repo.maven.apache.org/maven2/org/objenesis/objenesis/3.3/objenesis-3.3.jar -o lib/objenesis-3.3.jar
```

## Компіляція програми

```bash
javac -cp "lib/*" -d out Student.java Main.java MainTest.java StudentEqualsTest.java
```

## Запуск програми (Windows)

```bash
java -cp "out;lib/*" Main
```

## Результат серіалізації

```json
{
  "name": "Iryna",
  "age": 35,
  "group": "IP-zp51",
  "averageGrade": 95.5
}
```

## Результат порівняння об'єктів

```text
equals(): true
Same reference: false
Equal hash codes: true
```

Початковий та відновлений об'єкти мають однакові
значення полів, але є різними екземплярами.

## Автоматизоване тестування

```bash
java -cp "out;lib/*" MainTest
```

| № | Тестовий сценарій | Результат |
|---|---|---|
| 1 | Рефлексивність | PASSED |
| 2 | Рівність об'єктів | PASSED |
| 3 | Симетричність | PASSED |
| 4 | Транзитивність | PASSED |
| 5 | Різні імена | PASSED |
| 6 | Різний вік | PASSED |
| 7 | Різні групи | PASSED |
| 8 | Різні середні бали | PASSED |
| 9 | Порівняння з null | PASSED |
| 10 | Порівняння з іншим типом | PASSED |
| 11 | Рівність хеш-кодів | PASSED |
| 12 | Серіалізація та десеріалізація | PASSED |

## Перевірка EqualsVerifier

```bash
java -cp "out;lib/*" StudentEqualsTest
```

Результат:

```text
EqualsVerifier: PASSED
equals() and hashCode() contract verified.
```

## Висновки

Реалізовано клас Student із перевизначеними методами
equals(), hashCode() та toString().

Виконано серіалізацію та десеріалізацію об'єктів
за допомогою бібліотеки Gson.

Проведено автоматизоване тестування та додаткову
перевірку контракту equals() і hashCode()
за допомогою EqualsVerifier.

## Автор

Павленко Ірина

Група ІП-зп51

КПІ ім. Ігоря Сікорського, 2026