-- Очищаем таблицы перед добавлением данных
DELETE FROM credit_applications CASCADE;
DELETE FROM clients CASCADE;
DELETE FROM scoring_rules CASCADE;

-- Сбрасываем последовательности
ALTER SEQUENCE IF EXISTS clients_id_seq RESTART WITH 1;
ALTER SEQUENCE IF EXISTS scoring_rules_id_seq RESTART WITH 1;
ALTER SEQUENCE IF EXISTS credit_applications_id_seq RESTART WITH 1;

-- Вставка скоринговых правил (пример)
INSERT INTO scoring_rules (rule_name, condition_description, points, active) VALUES
                                                                                 ('Возраст меньше 25', 'Клиент моложе 25 лет', -10, TRUE),
                                                                                 ('Постоянный клиент', 'Клиент с более чем 2 кредитными заявками', 15, TRUE),
                                                                                 ('Высокий доход', 'Сумма кредита менее 1_000_000 руб.', 20, TRUE);

-- Вставка 23 клиентов
INSERT INTO clients (first_name, last_name, passport_data, phone_number, email, birth_date, created_date) VALUES
                                                                                                              ('Иван', 'Иванов', 'AB1234001', '+7 900 0000001', 'ivan1@example.com', '1980-01-01', CURRENT_TIMESTAMP),
                                                                                                              ('Олег', 'Петров', 'AB1234002', '+7 900 0000002', 'oleg2@example.com', '1975-05-05', CURRENT_TIMESTAMP),
                                                                                                              ('Мария', 'Сидорова', 'AB1234003', '+7 900 0000003', 'maria3@example.com', '1990-10-10', CURRENT_TIMESTAMP),
                                                                                                              ('Елена', 'Кузнецова', 'AB1234004', '+7 900 0000004', 'elena4@example.com', '1985-03-20', CURRENT_TIMESTAMP),
                                                                                                              ('Андрей', 'Смирнов', 'AB1234005', '+7 900 0000005', 'andrey5@example.com', '1978-07-15', CURRENT_TIMESTAMP),
                                                                                                              ('Ольга', 'Попова', 'AB1234006', '+7 900 0000006', 'olga6@example.com', '1992-11-30', CURRENT_TIMESTAMP),
                                                                                                              ('Владимир', 'Лебедев', 'AB1234007', '+7 900 0000007', 'vladimir7@example.com', '1988-06-25', CURRENT_TIMESTAMP),
                                                                                                              ('Наталья', 'Новикова', 'AB1234008', '+7 900 0000008', 'natalia8@example.com', '1977-09-19', CURRENT_TIMESTAMP),
                                                                                                              ('Дмитрий', 'Морозов', 'AB1234009', '+7 900 0000009', 'dmitry9@example.com', '1983-12-01', CURRENT_TIMESTAMP),
                                                                                                              ('Татьяна', 'Васильева', 'AB1234010', '+7 900 0000010', 'tatiana10@example.com', '1995-04-07', CURRENT_TIMESTAMP),
                                                                                                              ('Сергей', 'Зайцев', 'AB1234011', '+7 900 0000011', 'sergey11@example.com', '1981-02-22', CURRENT_TIMESTAMP),
                                                                                                              ('Ирина', 'Соколова', 'AB1234012', '+7 900 0000012', 'irina12@example.com', '1986-08-18', CURRENT_TIMESTAMP),
                                                                                                              ('Михаил', 'Орлов', 'AB1234013', '+7 900 0000013', 'mikhail13@example.com', '1979-01-05', CURRENT_TIMESTAMP),
                                                                                                              ('Екатерина', 'Макарова', 'AB1234014', '+7 900 0000014', 'ekaterina14@example.com', '1993-03-14', CURRENT_TIMESTAMP),
                                                                                                              ('Алексей', 'Козлов', 'AB1234015', '+7 900 0000015', 'aleksey15@example.com', '1984-07-29', CURRENT_TIMESTAMP),
                                                                                                              ('Виктория', 'Николаева', 'AB1234016', '+7 900 0000016', 'victoria16@example.com', '1991-06-05', CURRENT_TIMESTAMP),
                                                                                                              ('Роман', 'Дмитриев', 'AB1234017', '+7 900 0000017', 'roman17@example.com', '1976-09-22', CURRENT_TIMESTAMP),
                                                                                                              ('Оксана', 'Темирова', 'AB1234018', '+7 900 0000018', 'oksana18@example.com', '1989-05-10', CURRENT_TIMESTAMP),
                                                                                                              ('Константин', 'Гордеев', 'AB1234019', '+7 900 0000019', 'konstantin19@example.com', '1982-11-27', CURRENT_TIMESTAMP),
                                                                                                              ('Людмила', 'Федорова', 'AB1234020', '+7 900 0000020', 'lyudmila20@example.com', '1974-08-16', CURRENT_TIMESTAMP),
                                                                                                              ('Николай', 'Белов', 'AB1234021', '+7 900 0000021', 'nikolay21@example.com', '1987-12-12', CURRENT_TIMESTAMP),
                                                                                                              ('Полина', 'Воронова', 'AB1234022', '+7 900 0000022', 'polina22@example.com', '1994-10-04', CURRENT_TIMESTAMP),
                                                                                                              ('Вадим', 'Крылов', 'AB1234023', '+7 900 0000023', 'vadim23@example.com', '1980-04-09', CURRENT_TIMESTAMP);

-- Вставка кредитных заявок (от 1 до 10 заявок на клиента)
-- Для краткости сгенерируем 1..10 заявок на каждого клиента с процентами

INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
-- Для клиента 1 (10 заявок)
(1, 500000.00, 'APPROVED', '2025-01-01 10:00:00', '2025-01-05 12:00:00', 85),
(1, 300000.00, 'NEW', '2025-02-01 11:00:00', NULL, NULL),
(1, 700000.00, 'REJECTED', '2025-03-01 12:00:00', '2025-03-03 09:00:00', 50),
(1, 200000.00, 'APPROVED', '2025-04-01 13:00:00', '2025-04-06 12:00:00', 90),
(1, 1300000.00, 'APPROVED', '2025-05-01 14:00:00', '2025-05-05 11:00:00', 80),
(1, 700000.00, 'NEW', '2025-06-01 15:00:00', NULL, NULL),
(1, 600000.00, 'APPROVED', '2025-07-01 10:00:00', '2025-07-07 16:00:00', 88),
(1, 450000.00, 'REJECTED', '2025-08-01 09:30:00', '2025-08-04 10:00:00', 40),
(1, 100000.00, 'APPROVED', '2025-09-01 08:00:00', '2025-09-06 14:00:00', 92),
(1, 850000.00, 'APPROVED', '2025-10-01 11:00:00', '2025-10-05 15:00:00', 86),

-- Для клиента 2 (5 заявок)
(2, 400000.00, 'NEW', '2025-01-15 12:00:00', NULL, NULL),
(2, 500000.00, 'APPROVED', '2025-02-20 11:00:00', '2025-02-25 13:00:00', 75),
(2, 850000.00, 'REJECTED', '2025-03-15 10:30:00', '2025-03-20 09:00:00', 55),
(2, 300000.00, 'APPROVED', '2025-04-10 09:00:00', '2025-04-15 16:00:00', 82),
(2, 670000.00, 'NEW', '2025-05-05 14:00:00', NULL, NULL),

-- Для клиента 3 (3 заявки)
(3, 750000.00, 'APPROVED', '2025-01-05 14:00:00', '2025-01-10 15:00:00', 88),
(3, 500000.00, 'REJECTED', '2025-02-07 13:00:00', '2025-02-12 16:00:00', 50),
(3, 600000.00, 'NEW', '2025-03-10 11:00:00', NULL, NULL);

-- Клиент 4 (7 заявок)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (4, 400000.00, 'APPROVED', '2025-02-01 09:00:00', '2025-02-05 13:00:00', 82),
                                                                                                     (4, 850000.00, 'NEW', '2025-02-15 10:00:00', NULL, NULL),
                                                                                                     (4, 600000.00, 'REJECTED', '2025-03-01 14:00:00', '2025-03-06 15:00:00', 48),
                                                                                                     (4, 300000.00, 'APPROVED', '2025-03-15 12:00:00', '2025-03-20 10:00:00', 87),
                                                                                                     (4, 500000.00, 'NEW', '2025-04-01 09:30:00', NULL, NULL),
                                                                                                     (4, 750000.00, 'APPROVED', '2025-04-20 11:00:00', '2025-04-25 17:00:00', 86),
                                                                                                     (4, 1000000.00, 'REJECTED', '2025-05-05 10:00:00', '2025-05-10 14:00:00', 60);

-- Клиент 5 (4 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (5, 250000.00, 'APPROVED', '2025-01-10 10:00:00', '2025-01-15 12:00:00', 80),
                                                                                                     (5, 700000.00, 'NEW', '2025-02-12 13:30:00', NULL, NULL),
                                                                                                     (5, 500000.00, 'REJECTED', '2025-03-18 09:30:00', '2025-03-23 11:00:00', 55),
                                                                                                     (5, 600000.00, 'APPROVED', '2025-04-22 14:00:00', '2025-04-27 10:00:00', 85);

-- Клиент 6 (6 заявок)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (6, 400000.00, 'NEW', '2025-02-05 08:00:00', NULL, NULL),
                                                                                                     (6, 1000000.00, 'APPROVED', '2025-02-25 11:00:00', '2025-03-02 13:00:00', 88),
                                                                                                     (6, 350000.00, 'REJECTED', '2025-03-15 12:30:00', '2025-03-20 14:00:00', 50),
                                                                                                     (6, 750000.00, 'APPROVED', '2025-04-10 10:00:00', '2025-04-15 15:00:00', 90),
                                                                                                     (6, 900000.00, 'NEW', '2025-05-01 14:00:00', NULL, NULL),
                                                                                                     (6, 500000.00, 'APPROVED', '2025-05-20 09:00:00', '2025-05-25 16:00:00', 84);

-- Клиент 7 (3 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (7, 300000.00, 'APPROVED', '2025-01-12 09:00:00', '2025-01-17 13:00:00', 82),
                                                                                                     (7, 850000.00, 'REJECTED', '2025-02-20 11:00:00', '2025-02-25 11:30:00', 55),
                                                                                                     (7, 650000.00, 'NEW', '2025-03-18 10:30:00', NULL, NULL);

-- Клиент 8 (5 заявок)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (8, 200000.00, 'APPROVED', '2025-01-08 12:00:00', '2025-01-13 15:00:00', 85),
                                                                                                     (8, 450000.00, 'NEW', '2025-02-18 09:00:00', NULL, NULL),
                                                                                                     (8, 780000.00, 'REJECTED', '2025-03-25 14:00:00', '2025-03-30 12:00:00', 58),
                                                                                                     (8, 1000000.00, 'APPROVED', '2025-04-05 15:00:00', '2025-04-10 10:00:00', 90),
                                                                                                     (8, 600000.00, 'NEW', '2025-05-12 11:00:00', NULL, NULL);

-- Клиент 9 (8 заявок)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (9, 350000.00, 'APPROVED', '2025-01-10 11:00:00', '2025-01-15 16:00:00', 88),
                                                                                                     (9, 650000.00, 'NEW', '2025-02-14 13:00:00', NULL, NULL),
                                                                                                     (9, 700000.00, 'APPROVED', '2025-03-20 09:30:00', '2025-03-25 11:00:00', 86),
                                                                                                     (9, 800000.00, 'REJECTED', '2025-04-18 12:00:00', '2025-04-23 14:00:00', 55),
                                                                                                     (9, 250000.00, 'APPROVED', '2025-05-22 10:00:00', '2025-05-27 15:00:00', 85),
                                                                                                     (9, 900000.00, 'NEW', '2025-06-15 11:00:00', NULL, NULL),
                                                                                                     (9, 500000.00, 'REJECTED', '2025-07-10 14:00:00', '2025-07-15 09:00:00', 52),
                                                                                                     (9, 750000.00, 'APPROVED', '2025-08-05 10:30:00', '2025-08-10 14:30:00', 88);

-- Клиент 10 (1 заявка)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
    (10, 600000.00, 'NEW', '2025-01-05 11:00:00', NULL, NULL);

-- Клиент 11 (2 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (11, 400000.00, 'APPROVED', '2025-02-10 10:00:00', '2025-02-15 13:00:00', 85),
                                                                                                     (11, 700000.00, 'REJECTED', '2025-03-12 09:00:00', '2025-03-17 14:00:00', 50);

-- Клиент 12 (10 заявок)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (12, 500000.00, 'APPROVED', '2025-01-01 09:00:00', '2025-01-06 10:00:00', 88),
                                                                                                     (12, 800000.00, 'REJECTED', '2025-02-02 11:00:00', '2025-02-07 14:00:00', 48),
                                                                                                     (12, 600000.00, 'NEW', '2025-03-03 12:30:00', NULL, NULL),
                                                                                                     (12, 750000.00, 'APPROVED', '2025-04-04 10:30:00', '2025-04-09 15:00:00', 85),
                                                                                                     (12, 900000.00, 'REJECTED', '2025-05-05 11:30:00', '2025-05-10 09:00:00', 55),
                                                                                                     (12, 400000.00, 'APPROVED', '2025-06-06 09:00:00', '2025-06-11 14:00:00', 87),
                                                                                                     (12, 350000.00, 'NEW', '2025-07-07 08:30:00', NULL, NULL),
                                                                                                     (12, 650000.00, 'APPROVED', '2025-08-08 14:00:00', '2025-08-13 16:00:00', 89),
                                                                                                     (12, 550000.00, 'REJECTED', '2025-09-09 13:00:00', '2025-09-14 10:00:00', 53),
                                                                                                     (12, 450000.00, 'APPROVED', '2025-10-10 10:00:00', '2025-10-15 15:00:00', 90);

-- Клиент 13 (3 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (13, 600000.00, 'NEW', '2025-01-20 10:00:00', NULL, NULL),
                                                                                                     (13, 700000.00, 'APPROVED', '2025-02-21 11:00:00', '2025-02-26 12:00:00', 82),
                                                                                                     (13, 300000.00, 'REJECTED', '2025-03-22 12:00:00', '2025-03-27 09:00:00', 45);

-- Клиент 14 (4 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (14, 550000.00, 'APPROVED', '2025-02-01 09:00:00', '2025-02-06 10:00:00', 84),
                                                                                                     (14, 400000.00, 'REJECTED', '2025-03-05 11:00:00', '2025-03-10 14:00:00', 50),
                                                                                                     (14, 650000.00, 'NEW', '2025-04-10 10:30:00', NULL, NULL),
                                                                                                     (14, 700000.00, 'APPROVED', '2025-05-15 09:00:00', '2025-05-20 15:00:00', 87);

-- Клиент 15 (5 заявок)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (15, 300000.00, 'APPROVED', '2025-01-12 12:00:00', '2025-01-17 13:30:00', 86),
                                                                                                     (15, 450000.00, 'REJECTED', '2025-02-18 11:00:00', '2025-02-23 15:00:00', 52),
                                                                                                     (15, 700000.00, 'NEW', '2025-03-24 10:30:00', NULL, NULL),
                                                                                                     (15, 800000.00, 'APPROVED', '2025-04-30 09:00:00', '2025-05-05 14:00:00', 89),
                                                                                                     (15, 600000.00, 'APPROVED', '2025-06-05 14:00:00', '2025-06-10 10:00:00', 88);

-- Клиент 16 (2 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (16, 500000.00, 'NEW', '2025-01-10 09:00:00', NULL, NULL),
                                                                                                     (16, 750000.00, 'APPROVED', '2025-02-15 11:00:00', '2025-02-20 13:00:00', 85);

-- Клиент 17 (1 заявка)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
    (17, 850000.00, 'REJECTED', '2025-03-10 10:00:00', '2025-03-15 15:00:00', 48);

-- Клиент 18 (6 заявок)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (18, 300000.00, 'APPROVED', '2025-01-20 08:00:00', '2025-01-25 12:00:00', 88),
                                                                                                     (18, 400000.00, 'NEW', '2025-02-15 09:00:00', NULL, NULL),
                                                                                                     (18, 550000.00, 'REJECTED', '2025-03-10 14:00:00', '2025-03-15 15:00:00', 50),
                                                                                                     (18, 700000.00, 'APPROVED', '2025-04-12 10:00:00', '2025-04-17 13:00:00', 90),
                                                                                                     (18, 800000.00, 'NEW', '2025-05-10 15:00:00', NULL, NULL),
                                                                                                     (18, 650000.00, 'APPROVED', '2025-06-08 11:00:00', '2025-06-13 14:00:00', 85);

-- Клиент 19 (3 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (19, 600000.00, 'NEW', '2025-01-01 12:00:00', NULL, NULL),
                                                                                                     (19, 700000.00, 'APPROVED', '2025-02-02 10:00:00', '2025-02-07 15:00:00', 87),
                                                                                                     (19, 550000.00, 'REJECTED', '2025-03-03 11:00:00', '2025-03-08 09:00:00', 53);

-- Клиент 20 (4 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (20, 300000.00, 'APPROVED', '2025-01-15 09:00:00', '2025-01-20 12:00:00', 84),
                                                                                                     (20, 450000.00, 'NEW', '2025-02-16 14:00:00', NULL, NULL),
                                                                                                     (20, 700000.00, 'REJECTED', '2025-03-17 10:00:00', '2025-03-22 13:00:00', 50),
                                                                                                     (20, 600000.00, 'APPROVED', '2025-04-18 11:00:00', '2025-04-23 15:00:00', 86);

-- Клиент 21 (1 заявка)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
    (21, 800000.00, 'NEW', '2025-05-01 10:00:00', NULL, NULL);

-- Клиент 22 (2 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (22, 450000.00, 'APPROVED', '2025-01-05 11:00:00', '2025-01-10 14:00:00', 85),
                                                                                                     (22, 700000.00, 'REJECTED', '2025-02-06 09:30:00', '2025-02-11 12:00:00', 50);

-- Клиент 23 (3 заявки)
INSERT INTO credit_applications (client_id, amount, status, creation_date, decision_date, score) VALUES
                                                                                                     (23, 500000.00, 'APPROVED', '2025-03-05 10:00:00', '2025-03-10 15:00:00', 88),
                                                                                                     (23, 600000.00, 'NEW', '2025-04-06 14:00:00', NULL, NULL),
                                                                                                     (23, 400000.00, 'REJECTED', '2025-05-07 09:00:00', '2025-05-12 10:00:00', 52);

