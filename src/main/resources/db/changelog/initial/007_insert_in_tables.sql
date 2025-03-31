insert into users(name, surname, age, email, password, phone_number, avatar, account_type, enabled, role_id)
VALUES (
           'Ivan',
           'Ivanov',
           25,
           'qwe@qwe.qwe',
           '$2a$12$ExGdmrKlq4iHp6W67HTyzuqpkQH6l1sZFX5nAf6.KJuW2V9HkL8Uy',
           '77777',
           'string',
           'applicant',
           TRUE,
           (select id from roles where role = 'ADMIN')
       ),
       (
           'Petr',
           'Petrov',
           24,
           'ewq@ewq.ewq',
           '$2a$12$ExGdmrKlq4iHp6W67HTyzuqpkQH6l1sZFX5nAf6.KJuW2V9HkL8Uy',
           '77577',
           'string',
           'employer',
           TRUE,
           (select id from roles where role = 'GUEST')
       ),
       (
           'User',
           'Userov',
           28,
           'user@user.user',
           '$2a$12$ExGdmrKlq4iHp6W67HTyzuqpkQH6l1sZFX5nAf6.KJuW2V9HkL8Uy',
           '77677',
           'string',
           'applicant',
           TRUE,
           (select id from roles where role = 'USER')
       );

INSERT INTO contact_types (type)
VALUES
    ('Email'),
    ('Телефон');

INSERT INTO categories (name, parent_id)
VALUES
    ('IT', NULL),
    ('Разработка', 1),
    ('Дизайн', NULL);

INSERT INTO resumes (applicant_id, name, category_id, salary, is_active, created_date, update_time)
VALUES
    (1, 'Java Developer', 2, 150000, true, '2024-01-01 10:00:00', '2024-01-01 10:00:00'),
    (1, 'Frontend Developer', 2, 120000, true, '2024-01-02 11:00:00', '2024-01-02 11:00:00');

INSERT INTO contacts_info (type_id, resume_id, contact_value)
VALUES
    (1, 1, 'ivan@example.com'),
    (2, 1, '+77771234567');

INSERT INTO education_info (resume_id, institution, program, start_date, end_date, degree)
VALUES
    (1, 'КГУ', 'Компьютерные науки', '2015-09-01', '2019-06-30', 'Бакалавр');

INSERT INTO work_experience_info (resume_id, years, company_name, position, responsibilities)
VALUES
    (1, 3, 'Tech Corp', 'Java Developer', 'Разработка backend-систем.');

INSERT INTO vacancies (name, description, category_id, salary, exp_from, exp_to, is_active, author_id, created_date, update_time)
VALUES
    ('Java Developer', 'Ищем Java разработчика с опытом от 3 лет.', 2, 200000, 3, 5, true, 2, '2024-01-03 12:00:00', '2024-01-03 12:00:00'),
    ('UI/UX Designer', 'Ищем дизайнера с опытом от 2 лет.', 3, 150000, 2, 4, true, 2, '2024-01-04 13:00:00', '2024-01-04 13:00:00');

INSERT INTO responded_applicants (resume_id, vacancy_id, confirmation)
VALUES
    (1, 1, true),
    (2, 2, false);

INSERT INTO messages (responded_applicant_id, content, timestamp)
VALUES
    (1, 'Здравствуйте, я хотел бы уточнить детали вакансии.', '2024-01-05 14:00:00'),
    (2, 'Можете рассказать о проекте?', '2024-01-06 15:00:00');