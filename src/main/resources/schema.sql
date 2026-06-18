create table student_t (
    student_id int auto_increment primary key,
    student_code varchar(20) not null,
    full_name varchar(100) not null,
    address varchar(255)
);

create table subject_t (
    subject_id int auto_increment primary key,
    subject_code varchar(20) not null,
    subject_name varchar(100) not null,
    credit int not null
);

create table student_score_t (
    student_score_id int auto_increment primary key,
    student_id int,
    subject_id int,
    score1 decimal(5,2),
    score2 decimal(5,2),
    constraint fk_student_id foreign key (student_id) references student_t(student_id),
    constraint fk_subject_id foreign key (subject_id) references subject_t(subject_id)
);
