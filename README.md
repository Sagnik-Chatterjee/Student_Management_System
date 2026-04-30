# 📚 Student Management System (Backend)

A RESTful backend application built using Spring Boot to manage students and schools. It provides APIs for student records, filtering, and school management.

---

Features

- Add, update, delete students
- Register schools
- Fetch students by:
  - School
  - Subject
  - Marks (greater than / less than conditions)
  - Roll number
- Calculate average marks automatically
- RESTful API design

---

Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL (or any JPA-supported DB)

---

## 📂 Project Structure
src/main/java/com/example/studentManager/
- controller # REST Controllers
- model # Entity classes (Student, School)
- service # Business logic
- repository # JPA Repositories
