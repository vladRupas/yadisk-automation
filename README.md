# Yandex.Disk Automation Tests

## О проекте
Минимальный пример автотестов для Яндекс.Диска с использованием Java, JUnit5 и RestAssured.  
Проверяет работу методов: GET, PUT, DELETE, POST (негативный тест).

## Структура проекта
```
src/
├─ main/java/utils/ApiClient.java
├─ main/resources/config.properties
└─ test/java/tests/FolderTests.java
```

## Настройка и запуск

1. Добавить переменную окружения в IDEA:  
   YANDEX_TOKEN=ваш_тестовый_токен

> Для запуска через Maven переменную окружения нужно задать в системе:

**Windows (PowerShell):**
```
$env:YANDEX_TOKEN="ваш_тестовый_токен"
```

2. Запустить тесты:
- Через IDEA: `FolderTests.java` → Run FolderTests
- Или через Maven: ```mvn test```

## Важно
- Токен не хранится в репозитории — безопасно публиковать на GitHub
- Тесты используют токен только из переменной окружения