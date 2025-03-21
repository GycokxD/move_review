drop table USERS cascade;

create table if not exists users
(
    id           int auto_increment primary key,
    name         varchar(100) NOT NULL,
    surname      varchar(100) NOT NULL,
    age          int,
    email        varchar(100) NOT NULL,
    password     varchar(100) NOT NULL,
    phone_number varchar(55)  NOT NULL,
    avatar       varchar(255),
    account_type varchar(55)  NOT NULL
);

create table if not exists contact_types
(
    id   int auto_increment primary key,
    type varchar(100) not null
);

create table if not exists categories
(
    id        int auto_increment primary key,
    name      varchar(255) not null,
    parent_id int,
    foreign key (parent_id) references categories (id)
        on delete restrict
        on update cascade
);

create table if not exists resumes
(
    id           int auto_increment primary key,
    applicant_id int          not null,
    foreign key (applicant_id) references users (id)
        on delete restrict
        on update cascade,
    name         varchar(255) not null,
    category_id  int          not null,
    foreign key (category_id) references categories (id)
        on delete restrict
        on update cascade,
    salary       real,
    is_active    boolean      not null,
    created_date timestamp    not null,
    update_time  timestamp
);

create table if not exists contacts_info
(
    id        int auto_increment primary key,
    type_id   int          not null,
    resume_id int          not null,
    contact_value     varchar(255) not null,
    foreign key (type_id) references contact_types (id)
        on delete restrict
        on update cascade,
    foreign key (resume_id) references resumes (id)
        on delete restrict
        on update cascade
);

create table if not exists education_info
(
    id          int auto_increment primary key,
    resume_id   int          not null,
    foreign key (resume_id) references resumes (id)
        on delete restrict
        on update cascade,
    institution varchar(255) NOT NULL,
    program     varchar(255) NOT NULL,
    start_date  date         NOT NULL,
    end_date    date,
    degree      varchar(50)
);

create table if not exists vacancies
(
    id           int auto_increment primary key,
    name         varchar(255) not null,
    description  text,
    category_id  int          not null,
    foreign key (category_id) references categories (id)
        on delete restrict
        on update cascade,
    salary       real,
    exp_from     int,
    exp_to       int,
    is_active    boolean      not null,
    author_id    int          not null,
    foreign key (author_id) references users (id)
        on delete restrict
        on update cascade,
    created_date timestamp    not null,
    update_time  timestamp
);

create table if not exists responded_applicants
(
    id           int auto_increment primary key,
    resume_id    int     not null,
    vacancy_id   int     not null,
    confirmation boolean not null,
    foreign key (resume_id) references resumes (id)
        on delete restrict
        on update cascade,
    foreign key (vacancy_id) references vacancies (id)
        on delete restrict
        on update cascade
);

create table if not exists messages
(
    id                     int auto_increment primary key,
    responded_applicant_id int       not null,
    content                text      not null,
    timestamp              timestamp not null,
    foreign key (responded_applicant_id) references responded_applicants (id)
        on delete restrict
        on update cascade
);

create table if not exists work_experience_info
(
    id               int auto_increment primary key,
    resume_id        int          not null,
    years            int          not null,
    company_name     varchar(255) NOT NULL,
    position         varchar(255) NOT NULL,
    responsibilities varchar(255) NOT NULL,
    foreign key (resume_id) references resumes (id)
);

-- INSERT INTO users (name, surname, age, email, password, phone_number, avatar, account_type)
-- VALUES
--     ('Иван', 'Иванов', 25, 'ivan@example.com', 'password123',  '+77771234567', 'ivan_avatar.jpg', 'applicant'),
--     ('Петр', 'Петров', 30, 'petr@example.com', 'password456',  '+77771234567', 'petr_avatar.jpg', 'employer', );
--
-- INSERT INTO contact_types (type)
-- VALUES
--     ('Email'),
--     ('Телефон');
--
-- INSERT INTO categories (name, parent_id)
-- VALUES
--     ('IT', NULL),
--     ('Разработка', 1),
--     ('Дизайн', NULL);
--
-- INSERT INTO resumes (applicant_id, name, category_id, salary, is_active, created_date, update_time)
-- VALUES
--     (1, 'Java Developer', 2, 150000, true, '2024-01-01 10:00:00', '2024-01-01 10:00:00'),
--     (1, 'Frontend Developer', 2, 120000, true, '2024-01-02 11:00:00', '2024-01-02 11:00:00');
--
-- INSERT INTO contacts_info (type_id, resume_id, contact_value)
-- VALUES
--     (1, 1, 'ivan@example.com'),
--     (2, 1, '+77771234567');
--
-- INSERT INTO education_info (resume_id, institution, program, start_date, end_date, degree)
-- VALUES
--     (1, 'КГУ', 'Компьютерные науки', '2015-09-01', '2019-06-30', 'Бакалавр');
--
-- INSERT INTO work_experience_info (resume_id, years, company_name, position, responsibilities)
-- VALUES
--     (1, 3, 'Tech Corp', 'Java Developer', 'Разработка backend-систем.');
--
-- INSERT INTO vacancies (name, description, category_id, salary, exp_from, exp_to, is_active, author_id, created_date, update_time)
-- VALUES
--     ('Java Developer', 'Ищем Java разработчика с опытом от 3 лет.', 2, 200000, 3, 5, true, 2, '2024-01-03 12:00:00', '2024-01-03 12:00:00'),
--     ('UI/UX Designer', 'Ищем дизайнера с опытом от 2 лет.', 3, 150000, 2, 4, true, 2, '2024-01-04 13:00:00', '2024-01-04 13:00:00');
--
-- INSERT INTO responded_applicants (resume_id, vacancy_id, confirmation)
-- VALUES
--     (1, 1, true),
--     (2, 2, false);
--
-- INSERT INTO messages (responded_applicant_id, content, timestamp)
-- VALUES
--     (1, 'Здравствуйте, я хотел бы уточнить детали вакансии.', '2024-01-05 14:00:00'),
--     (2, 'Можете рассказать о проекте?', '2024-01-06 15:00:00');