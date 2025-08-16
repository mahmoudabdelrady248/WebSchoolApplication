create database eazyschool;
use eazyschool;

create table if not exists contact_msg(
    contact_id int auto_increment primary key,
    name varchar(100) not null,
    mobile_num varchar(10) not null,
    email varchar(100) not null,
    subject varchar(100) not null,
    message varchar(500) not null,
    status varchar(10) not null,
    created_at timestamp not null,
    created_by varchar(50) not null,
    updated_at timestamp default null,
    updated_by varchar(50) default null
);

create table if not exists holidays(
    day varchar(20) primary key,
    reason varchar(100) not null,
    type varchar(20) not null,
    created_at timestamp not null,
    created_by varchar(50) not null,
    updated_at timestamp default null,
    updated_by varchar(50) default null
);

create table if not exists roles(
    role_id int auto_increment primary key,
    role_name varchar(50) not null,
    created_at timestamp not null,
    created_by varchar(50) not null,
    updated_at timestamp default null,
    updated_by varchar(50) default null
);

create table if not exists address(
    address_id int auto_increment primary key,
    address1 varchar(200) not null,
    address2 varchar(200) default null,
    city varchar(50) not null,
    state varchar(50) not null,
    zip_code int not null,
    created_at timestamp not null,
    created_by varchar(50) not null,
    updated_at timestamp default null,
    updated_by varchar(50) default null
);

create table if not exists person(
    person_id int auto_increment,
    name varchar(100) not null,
    email varchar(50) not null,
    mobile_number varchar(10) not null,
    pwd varchar(200) not null,
    role_id int not null,
    address_id int not null,
    created_at timestamp not null,
    created_by varchar(50) not null,
    updated_at timestamp default null,
    updated_by varchar(50) default null,
    foreign key (address_id) references address(address_id),
    foreign key (role_id) references roles(role_id),
    primary key(person_id)
);

create table if not exists class(
    class_id int auto_increment,
    name varchar(100) not null,
    created_at timestamp not null,
    created_by varchar(50) not null,
    updated_at timestamp default null,
    updated_by varchar(50) default null,
    primary key(class_id)
);

Alter table person
Add column class_id int null after address_id,
Add constraint FK_CLASS_CLASS_ID foreign key (class_id) references class(class_id)

create table if not exists courses(
    course_id int auto_increment,
    name varchar(100) not null,
    fees varchar(10) not null,
    created_at timestamp not null,
    created_by varchar(50) not null,
    updated_at timestamp default null,
    updated_by varchar(50) default null,
    primary key(class_id)
);

create table if not exists person_courses(
    person_id int null not null,
    course_id int null not null,
    foreign key (person_id) references person(person_id),
    foreign key (course_id) references courses(course_id),
    primary key(person_id, course_id)
);