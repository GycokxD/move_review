create table if not exists users
(
    id           int auto_increment primary key,
    name         varchar(100) NOT NULL,
    surname      varchar(100) NOT NULL,
    age          int,
    email        varchar(100) NOT NULL unique,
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