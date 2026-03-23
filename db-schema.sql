-- ==========================================================
-- ЧАСТЬ 1: Создание пользователя и базы данных
-- (Выполнять под суперпользователем postgres)
-- ==========================================================
-- CREATE ROLE autoservice_user WITH LOGIN PASSWORD 'autoservice_pass';
-- CREATE DATABASE autoservice OWNER autoservice_user;

-- ==========================================================
-- ЧАСТЬ 2: Структура таблиц (Выполнять внутри базы autoservice)
-- ==========================================================

-- Очистка старых таблиц (для возможности перезапуска скрипта)
DROP TABLE IF EXISTS parts CASCADE;
DROP TABLE IF EXISTS services CASCADE;
DROP TABLE IF EXISTS vehicles CASCADE;
DROP TABLE IF EXISTS owners CASCADE;
DROP TABLE IF EXISTS employees CASCADE;

-- 1. Таблица владельцев (Owners)
CREATE TABLE owners (
                        id SERIAL PRIMARY KEY,
                        last_name VARCHAR(100) NOT NULL,
                        first_name VARCHAR(100) NOT NULL,
                        middle_name VARCHAR(100),
                        phone VARCHAR(30) NOT NULL UNIQUE
);

-- 2. Таблица транспортных средств (Vehicles)
CREATE TABLE vehicles (
                          id SERIAL PRIMARY KEY,
                          owner_id INT NOT NULL REFERENCES owners(id) ON DELETE CASCADE,
                          plate_number VARCHAR(20) NOT NULL UNIQUE,
                          brand VARCHAR(100) NOT NULL,
                          manufacture_year INT NOT NULL CHECK (manufacture_year >= 1900 AND manufacture_year <= extract(year from now())::int)
    );

-- 3. Таблица сотрудников (Employees)
CREATE TABLE employees (
                           id SERIAL PRIMARY KEY,
                           last_name VARCHAR(100) NOT NULL,
                           first_name VARCHAR(100) NOT NULL,
                           middle_name VARCHAR(100),
                           birth_date DATE NOT NULL,
                           address TEXT NOT NULL,
                           phone TEXT NOT NULL,
                           position VARCHAR(100) NOT NULL,
                           salary NUMERIC(10,2) NOT NULL CHECK (salary >= 0),
                           work_experience_years INT NOT NULL CHECK (work_experience_years >= 0),
                           work_schedule VARCHAR(100) NOT NULL,
                           seniority_bonus NUMERIC(10,2) NOT NULL CHECK (seniority_bonus >= 0)
);

-- 4. Таблица журналов ремонта (Services)
CREATE TABLE services (
                          id SERIAL PRIMARY KEY,
                          vehicle_id INT NOT NULL REFERENCES vehicles(id) ON DELETE CASCADE,
                          employee_id INT REFERENCES employees(id) ON DELETE SET NULL, -- Мастер, проводивший ремонт
                          service_date DATE NOT NULL,
                          issue_description TEXT NOT NULL,
                          repair_description TEXT,
                          completed_date DATE -- Если NULL, значит машина еще в ремонте
);

-- 5. Таблица замененных запчастей (Parts)
CREATE TABLE parts (
                       id SERIAL PRIMARY KEY,
                       service_id INT NOT NULL REFERENCES services(id) ON DELETE CASCADE,
                       part_name VARCHAR(200) NOT NULL,
                       part_number VARCHAR(100) NOT NULL
);

-- ==========================================================
-- ЧАСТЬ 3: Наполнение тестовыми данными
-- ==========================================================

-- Добавляем 1200 владельцев (для условия 1000+)
INSERT INTO owners (last_name, first_name, middle_name, phone)
SELECT
    'Иванов' || i,
    'Иван' || i,
    'Иванович' || i,
    '+7-900-' || LPAD((1000000 + i)::text, 7, '0')
FROM generate_series(1, 1200) AS t(i);

-- Добавляем 800 автомобилей, привязанных к первым 800 владельцам
INSERT INTO vehicles (owner_id, plate_number, brand, manufacture_year)
SELECT i,
       (ARRAY['А','В','Е','К','М','Н','О','Р','С','Т','У','Х'])[1 + (i % 12)] || LPAD((i)::text, 3, '0') || 'РР77',
       (ARRAY['Toyota','Lada','Ford','Kia','Hyundai','BMW','Mercedes','Nissan'])[1 + (i % 8)],
       2000 + (i % 24)
FROM generate_series(1, 800) AS t(i);

-- Добавляем сотрудников (Механики и Слесари)
INSERT INTO employees (last_name, first_name, middle_name, birth_date, address, phone, position, salary, work_experience_years, work_schedule, seniority_bonus)
VALUES
    ('Петров','Пётр','Петрович','1985-07-14','ул. Ленина, 10','+7-901-0000000','Старший механик',65000,8,'9:00-18:00',5000),
    ('Сидоров','Сидор','Сидорович','1978-02-20','ул. Советская, 32','+7-902-0000001','Автослесарь',48000,12,'8:00-17:00',7500),
    ('Кузнецов','Алексей','Павлович','1992-11-05','ул. Мира, 5','+7-903-1112233','Электрик',55000,4,'10:00-19:00',2000);

-- Добавляем 400 записей о ремонтах
INSERT INTO services (vehicle_id, employee_id, service_date, issue_description, repair_description, completed_date)
SELECT
    v.id,
    (SELECT id FROM employees ORDER BY RANDOM() LIMIT 1),
    CURRENT_DATE - (v.id % 60), 
    'Плановое ТО или жалоба на стук #' || v.id, 
    'Замена масла, фильтров и диагностика подвески', 
    CASE WHEN v.id % 5 = 0 THEN NULL ELSE CURRENT_DATE - (v.id % 55) END -- Каждая 5-я машина "в работе"
FROM vehicles v LIMIT 400;

-- Добавляем запчасти к проведенным ремонтам
INSERT INTO parts (service_id, part_name, part_number)
SELECT id, 'Масляный фильтр', 'FLT-' || id FROM services;

INSERT INTO parts (service_id, part_name, part_number)
SELECT id, 'Моторное масло 5W30', 'OIL-SYNTH' FROM services WHERE id % 2 = 0;

-- ==========================================================
-- ЧАСТЬ 4: Выдача прав пользователю
-- ==========================================================
GRANT ALL ON SCHEMA public TO autoservice_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO autoservice_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO autoservice_user;

-- Проверка:
-- SELECT count(*) FROM owners; -- Должно быть 1200