# Лабораторна робота №4 — Generics

## Мета роботи

Ознайомитися з механізмом узагальненого програмування
(Generics) у Java, використанням параметризованих класів,
обмежених типів, Wildcard, серіалізацією об'єктів
та модульним тестуванням.

## Завдання

Варіант 1. Розробити систему транспортних засобів
та пасажирів із використанням Generics.

Реалізувати обмеження типів пасажирів для різних
транспортних засобів, посадку та висадку пасажирів,
підрахунок загальної кількості пасажирів на дорозі,
збереження та зчитування об'єктів із файлу.

## Використані технології

- Java 17
- Generics
- Wildcard
- Java Collections Framework
- ObjectOutputStream
- ObjectInputStream
- JUnit 5
- MVC
- Visual Studio Code
- Git Bash

## Структура проєкту

```text
Lab_04/
├── model/
│   ├── Human.java
│   ├── Firefighter.java
│   ├── Policeman.java
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Bus.java
│   ├── Taxi.java
│   ├── FireTruck.java
│   ├── PoliceCar.java
│   └── Road.java
├── controller/
│   └── TransportController.java
├── view/
│   └── TransportView.java
├── service/
│   └── PassengerService.java
├── tests/
│   └── TransportTest.java
├── Main.java
└── README.md
```

## Реалізований функціонал

- Ієрархія класів пасажирів і транспортних засобів.
- Використання параметризованих класів.
- Обмеження допустимих типів пасажирів.
- Визначення максимальної кількості місць.
- Визначення кількості зайнятих місць.
- Посадка та висадка пасажирів.
- Обробка виняткових ситуацій.
- Підрахунок загальної кількості пасажирів на дорозі.
- Збереження пасажирів у файл passengers.dat.
- Зчитування пасажирів із файлу.
- Консольне меню користувача.
- Автоматизоване модульне тестування.

## Обмеження типів пасажирів

| Транспорт | Допустимі типи пасажирів |
|---|---|
| Bus | Human, Firefighter, Policeman |
| Taxi | Human, Firefighter, Policeman |
| FireTruck | Firefighter |
| PoliceCar | Policeman |

## Компіляція програми

Команди виконуються в Git Bash із папки Lab_04.

```bash
javac -d out model/*.java service/*.java view/*.java controller/*.java Main.java
```

## Запуск програми

```bash
java -cp out Main
```

## Консольне меню

1. Show all vehicles
2. Show total number of passengers
3. Save passengers to file
4. Load passengers from file
0. Exit

## Результати виконання програми

| Транспортний засіб | Максимальна місткість | Кількість пасажирів |
|---|---:|---:|
| Bus | 20 | 5 |
| Taxi | 4 | 3 |
| FireTruck | 6 | 2 |
| PoliceCar | 4 | 2 |
| Загалом | 34 | 12 |

Загальна кількість пасажирів на дорозі становить 12.

Збереження та зчитування об'єктів із файлу виконано
успішно. Типи та імена пасажирів після десеріалізації
відповідають початковим даним.

## Модульне тестування

Для автоматизованого тестування використано JUnit 5.

### Підключення бібліотеки

```bash
mkdir -p lib
curl -L https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar -o lib/junit-platform-console-standalone-1.11.4.jar
```

### Компіляція тестів

```bash
javac -cp "out;lib/junit-platform-console-standalone-1.11.4.jar" -d out tests/TransportTest.java
```

### Запуск тестів

```bash
java -jar lib/junit-platform-console-standalone-1.11.4.jar execute --class-path out --scan-class-path
```

### Результати тестування

| Тест | Результат |
|---|---|
| testBusPassengers | Passed |
| testTaxiPassengers | Passed |
| testFireTruckPassengers | Passed |
| testPoliceCarPassengers | Passed |
| testRemovePassenger | Passed |
| testVehicleOverflow | Passed |
| testRemoveAbsentPassenger | Passed |
| testRoadPassengerCount | Passed |
| testInvalidCapacity | Passed |

- Загальна кількість тестів: 9.
- Успішно виконано: 9.
- Провалено: 0.
- Пропущено: 0.
- Успішність тестування: 100%.
- Час контрольного запуску: 304 мс.

Тести успішно компілюються та виконуються через
термінал із явним зазначенням шляху до бібліотеки JUnit.

## Висновок

У ході лабораторної роботи реалізовано систему
транспортних засобів із використанням механізму
Generics у Java. Опрацьовано параметризовані класи,
обмеження типів, Wildcard, колекції, обробку винятків,
серіалізацію та десеріалізацію об'єктів.

Коректність роботи основних методів підтверджено
результатами дев'яти модульних тестів.

## Автор

Ірина Павленко

КПІ ім. Ігоря Сікорського

Спеціальність 121 — Інженерія програмного забезпечення

2026 рік