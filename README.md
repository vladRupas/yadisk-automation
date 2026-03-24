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

Покрытие тестами

Тесты включают проверку:

- Создание, проверка и удаление папок (PUT, GET, DELETE)
- Негативные кейсы: создание уже существующей папки, удаление несуществующей папки 
- POST метод для v1/disk/resources (ожидаем ошибку 405)
- Публичные ресурсы (v1/disk/public/resources) — GET и POST 
- Корзина (v1/disk/trash/resources) — GET, DELETE, PUT восстановление 
- Асинхронные операции (v1/disk/operations/{operation_id}) — GET статус операции 
- Информация о диске (v1/disk) — GET

## Важно
- Токен не хранится в репозитории — безопасно публиковать на GitHub
- Тесты используют токен только из переменной окружения