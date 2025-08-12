create database db_springthymeleaf_tsubasa;
use db_springthymeleaf_tsubasa;
create table customers(
                          id int auto_increment primary key,
                          full_name varchar(70),
                          phone_number varchar(20) not null unique ,
                          email varchar(100) not null unique ,
                          password varchar(100) not null,
                          address varchar(255) not null,
                          role enum('ADMIN','CUSTOMER') not null
);

create table rooms(
                      id int auto_increment primary key ,
                      room_name varchar(100) not null unique ,
                      room_type varchar(20) not null unique ,
                      status enum('PLACED','EMPTY') default 'EMPTY',
                      isDelete bit not null default 0,
                      price double not null check ( price>=1 ),
                      image varchar(255) not null
);
