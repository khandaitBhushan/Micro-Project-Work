

# ![Student Enrollment Form](./src/assets/db_image.png)

# Student Enrollment Form Project

## Project Description

The **Student Enrollment Form** is a web-based application to manage student records. Users can add, update, view, and reset student details. The application stores data in **JSONPowerDB** using a unique connection token.

This project demonstrates form validation, primary key checks, and live interaction with a cloud JSON database.

---

## Features

* Add new student records.
* Update existing student records by Roll No (primary key).
* Reset the form at any time.
* Validate input fields (no empty data allowed).
* Live display of all students in a table.
* Uses **Roll-No** as the primary key for unique identification.

---

## Tech Stack

* **Backend:** Java Spring Boot
* **Frontend:** HTML, CSS, JavaScript
* **Database:** JSONPowerDB
* **REST Client:** Spring RestTemplate

---

## Requirements

* Java 11+
* Maven 3+
* Internet connection (for JSONPowerDB API access)
* Modern browser for UI

---

## Database Details

* **Database Name:** `STUDENT_DB`
* **Relation Name:** `STUDENT`
* **Primary Key:** `Roll-No`
* **Fields:** Roll-No, Full-Name, Class, Birth-Date, Address, Enrollment-Date

**Connection Token:**
`90934875|-31949258536806446|90959624`

---

## Setup Instructions

### Backend

1. Clone or download the project.

2. Open in **NetBeans** or **IntelliJ IDEA**.

3. Ensure `pom.xml` has dependencies:

   * spring-boot-starter-web
   * spring-boot-starter-validation
   * jackson-databind
   * lombok
   * spring-boot-devtools

4. Run the application:

```bash
mvn spring-boot:run
```

5. Backend will run at `http://localhost:8080`.

### Frontend

1. Open `index.html` in browser.
2. Enter **Roll-No** to check if student exists.
3. Add/update/reset students using the form.
4. View all entries in the table below the form.

---

## API Endpoints

| Method | URL                   | Description             | Body                                                               |
| ------ | --------------------- | ----------------------- | ------------------------------------------------------------------ |
| POST   | `/api/student/add`    | Add new student         | `{rollNo, name, email, phone, address, birthDate, enrollmentDate}` |
| PUT    | `/api/student/update` | Update existing student | `{rollNo, name, email, phone, address, birthDate, enrollmentDate}` |
| DELETE | `/api/student/delete` | Delete student          | `{rollNo}`                                                         |
| GET    | `/api/student/all`    | Fetch all students      | -                                                                  |

**All endpoints use JSONPowerDB connection token**.

---

## Form Behavior

1. On page load, only Roll-No field is active.

2. Enter Roll-No:

   * **If not in DB:** enable `Save` and `Reset`.
   * **If in DB:** load student data, enable `Update` and `Reset`.

3. Fill in other fields and click the appropriate button.

4. Form cannot be submitted with empty required fields.

---

## Sample Data

| Roll-No | Full-Name        | Class      | Birth-Date | Address | Enrollment-Date |
| ------- | ---------------- | ---------- | ---------- | ------- | --------------- |
| 220     | Bhushan Khandait | Final Year | 2004-06-07 | Nagpur  | 2025-06-07      |
| 201     | Paul Deo         | 4          | 2004-06-07 | Nagpur  | 2025-06-09      |

---

## Notes

* Data is stored in JSONPowerDB cloud.
* Roll-No is unique; duplicate entries will update existing records.
* Reset clears all form fields and disables non-primary inputs.

---

## Future Enhancements

* Search/filter by student name or class.
* Pagination for large tables.
* Responsive UI for mobile devices.

---


