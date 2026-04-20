# Скриншотные тесты GO HARD Shop (Selenium + JUnit 5 + Allure)

Публичный объект тестирования: [https://gohardshop.com](https://gohardshop.com)

## Требования

- **JDK 17+** (переменная `JAVA_HOME` или JDK в стандартных путях; скрипт `run-tests.ps1` ищет типовые каталоги).
- **Google Chrome** (стабильная версия; драйвер подтягивается через WebDriverManager).
- **Apache Maven 3.8+** в `PATH` или распакованный [Apache Maven](https://maven.apache.org/download.cgi) в `tools/apache-maven-3.9.6` (как у локального прогона).

## Ключевые зоны UI под скриншоты

| Зона | Смысл проверки |
|------|----------------|
| Полный экран главной | Общий вид витрины, отсутствие «битой» вёрстки |
| Шапка / навигация | Логотип, меню доступны и визуально целостны |
| Основной контент (main / витрина) | Карточки товаров, цены, кнопки «В корзину» |
| Подвал | Контакты, ссылки, вторичная информация |

Тесты в `GoHardShopScreenshotTest` подбирают селекторы с запасными вариантами (`header`, `nav`, `main`, `footer` и т.д.), чтобы устойчиво работать при небольших изменениях вёрстки.

## Запуск тестов

Из корня проекта:

```text
mvn clean test
```

В Windows можно использовать скрипт (подставит `JAVA_HOME`, если найдёт JDK, и локальный Maven из `tools`, если он есть):

```text
.\run-tests.ps1 clean test
```

Скриншоты:

- во вложениях шагов Allure: `target/allure-results/` после прогона;
- файлы PNG: `target/screenshots/` (имя содержит метку времени).

## Отчёт Allure

После успешного `mvn test`:

```text
mvn allure:report
```

HTML-отчёт: `target/site/allure-maven-plugin/index.html` (откройте в браузере).

Онлайн-просмотр (если установлена команда `allure` в PATH):

```text
allure serve target/allure-results
```

## Структура

- `pom.xml` — зависимости Selenium 4, JUnit 5, Allure, WebDriverManager; Surefire с AspectJ для Allure.
- `src/test/java/com/gohard/test/GoHardShopBaseTest.java` — запуск Chrome, размер окна 1440×900.
- `src/test/java/com/gohard/test/GoHardShopScreenshotTest.java` — сценарии и проверки.
- `src/test/java/com/gohard/test/AllureScreenshotHelper.java` — скриншоты в Allure и на диск.
- `REPORT.md` — описание тестирования и анализ по заданию.
