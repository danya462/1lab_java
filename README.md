# JavaFX MVC Converter

Учебный проект-конвертер для лабораторной работы по JavaFX и архитектуре MVC.

## Что реализовано

- `Model`: хранение коэффициентов времени и логика конвертации
- `View`: интерфейс на FXML
- `Controller`: обработка кнопки, заполнение `ComboBox`, валидация ввода
- не менее 3 единиц измерения: секунды, минуты, часы, дни, недели
- поддержка дробных значений: например, `1.5` или `1,5`
- обработка ошибок: пустой ввод, не число, число <= 0, слишком большое число
- дополнительная опция для варианта 15:
  - Unix Timestamp
  - человекочитаемый формат (`через 2 дня`)
  - форматирование даты и времени

## Структура

- `src/main/java/converter/ConverterApp.java` - запуск JavaFX-приложения
- `src/main/java/converter/ModelDemo.java` - консольная проверка модели
- `src/main/java/converter/model/ConverterModel.java` - модель
- `src/main/java/converter/controller/ConverterController.java` - контроллер
- `src/main/java/converter/util/InputValidator.java` - валидация ввода
- `src/main/resources/converter/view/ConverterView.fxml` - интерфейс

## Как запускать

1. Откройте проект в IntelliJ IDEA, VS Code, NetBeans или Eclipse как Maven-проект.
2. Дождитесь, пока IDE подтянет зависимости `javafx-controls` и `javafx-fxml`.
3. Для GUI запустите Maven-задачу `javafx:run` или класс `converter.Launcher`.
4. Для проверки логики модели в консоли запустите класс `converter.ModelDemo`.

## Примечание

В `pom.xml` уже добавлены зависимости JavaFX, поэтому вручную подключать SDK обычно не нужно.
Рекомендуемый JDK для проекта: 17+.
