# Автосервисный центр (Java 17, Maven, WAR)

## Технологии
- Java 17
- Maven
- WAR
- Jakarta Servlet 6.0
- JSP + JSTL 3.0
- JDBC + PostgreSQL
- jBCrypt
- Tomcat 10.1+
- Bootstrap 5

## Структура БД
- owners
- vehicles
- services
- parts
- employees

## Запуск
1. Настройка PostgreSQL
   - Выполнить `db-schema.sql`.
   - Настроить пользователя `autoservice_user` и базу `autoservice`.

2. Настройка конфигурации
   - В `DbUtil` проверьте `JDBC_URL/USER/PASSWORD`.

3. Сборка
   - `mvn clean package`.

4. Развертывание
   - `target/autoservice.war` в Tomcat 10.1 `webapps`.

5. Открыть в браузере
   - `http://localhost:8080/autoservice/`.

## Функционал
- Просмотр владельцев (`/owners`), транспортных средств (`/vehicles`), статистика (`/stats`).
- CRUD владельцев и транспортных средств.
- Поиск и постраничный вывод.
- защита от SQL-инъекций и XSS (prepared statements + escape).
- Статистическая информация: общее количество записей, популярная марка.
