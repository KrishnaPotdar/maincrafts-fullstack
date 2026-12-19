# MainCrafts Full Stack Task 1

## 🚀 Landing Page + Contact Form (Spring Boot)

### Features
- Modern responsive dark-themed landing page (HTML/CSS)
- Contact form with Name, Email, Message
- Spring Boot backend to handle POST requests
- Form data printed in the terminal console

### Tech Stack
- Java 25
- Spring Boot 4.x
- HTML5, CSS3
- Maven

### How to Run Locally
1. Clone the repository.
2. Run the command: `mvnw.cmd spring-boot:run` (Windows) or `./mvnw spring-boot:run` (Mac/Linux)
3. Open `http://localhost:8080` in your browser.

-------------------------------------------------------------------------------------------------------------------

## Task 2 – MySQL Database Integration

Upgraded the existing Contact Form application by integrating a Spring Boot backend with MySQL using Spring Data JPA.

### Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- HTML & CSS

### Features
- Submit contact details through a contact form.
- Store submitted data in a MySQL database.
- Manage contact records using JPA Entity and Repository.
- Retrieve all saved contacts through a REST API.

### API Endpoint

| Method | Endpoint | Description |
|---|---|---|
| POST | `/contact` | Submit and save contact details |
| GET | `/contacts` | Retrieve all saved contacts in JSON format |

### Database
- Database: `contact_db`
- Table: `contacts`
- Automatically created and managed using Hibernate JPA.

### Implementation Result
Successfully tested form submission, database storage, and JSON data retrieval.

