## LIBRARY MANAGEMENT SYSTEM

A simple Library Management System web application developed using Java, Servlets, JDBC, HTML, and Oracle Database.
This system allows administrators to add and manage books and authors, and users to search and view book details using ISBN.

## TECHNOLOGIES USED

## Frontend

HTML

CSS

## Backend

Java

Servlets

JDBC

Database

Oracle Database

Server

Apache Tomcat

## FEATURES

Add Author

Add Book

Search Book using ISBN

View Book Details

Input validation for invalid data

Author and Book relationship using foreign key

## DATABASE STRUCTURE

## AUTHOR TABLE

Author_Tbl

Author_code (Primary Key)

Author_name

Contact_no

## BOOK TABLE

Book_Tbl

ISBN (Primary Key)

Book_title

Book_type

Author_code (Foreign Key)

Book_cost


## HOW TO RUN THE PROJECT

Import the project into Eclipse IDE

Configure Apache Tomcat Server

Create required tables in Oracle Database

Update database username and password in DBUtil.java

Run the project on the server

Open browser and access the application


## VALIDATION RULES

ISBN should not be empty

Book name should not be empty

Book type should be either G or T

Book cost must be greater than zero

Author must exist before adding a book

## FUTURE ENHANCEMENTS

User login and authentication

Book issue and return module

Search using author name

Improved UI design

Book availability status

DEVELOPED BY

Navaneetha C
