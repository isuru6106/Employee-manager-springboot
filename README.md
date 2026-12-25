# Employee Management System

## Project Overview

A web-based Employee Management System developed using Spring Boot, MySQL, Thymeleaf and Lombok.

## Features

- Register new employees
- View registered employees
- Update employee details
- Delete employee records
- Server-side input validation
- MySQL database integration
- REST API integration
- Responsive web interface

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- Lombok
- HTML and CSS
- Maven
- Git and GitHub

## Database Configuration

Create a database named employee_db using MySQL or phpMyAdmin.

Configure the database connection according to your local MySQL settings.

Development environment:
- Database: employee_db
- MySQL port: 3308
- Application port: 8082

Database credentials must be configured locally and must not be committed to GitHub.

## Running the Application

1. Clone the repository.
2. Start MySQL using XAMPP.
3. Create the employee_db database.
4. Configure local database credentials.
5. Run the application using:

    .\mvnw.cmd spring-boot:run

6. Open the application:

    http://localhost:8082/employees

## REST API

GET /api/employees

Returns registered employee records in JSON format.

## Testing

The following functionalities were manually tested:

- Employee creation
- Employee retrieval
- Employee update
- Employee deletion
- Required field validation
- Phone number validation
- MySQL database integration
- REST API GET request

## Version Control

Git and GitHub were used for version control, feature branch development and pull request merging.

## Academic Information

COSC 32133 / BECS 32263
Lab Sheet 05

## Author

Isuru Udeshitha
