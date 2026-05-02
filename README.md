## 🏥 Medical Store Application

A Spring Boot-based backend application designed using MVC architecture to manage medicines and companies.

### 🚀 Features
- Manage Companies and Medicines (CRUD operations)
- Establish relationship between Medicine and Company (Many-to-One)
- Custom database queries using JPQL
- Bulk insertion of medicines
- Fetch medicines by name, company, and manufacturing date
- Identify and delete expired medicines
- Update medicine price dynamically

### 🛠️ Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- JPQL
- MySQL 

### 🧠 Key Concepts Used
- MVC Architecture
- Dependency Injection (Spring @Autowired)
- JPA Entity Mapping (@Entity, @ManyToOne)
- Custom Queries using JPQL
- Transaction Management

### 📂 Project Structure
- Model: `Company`, `Medicine`
- Repository: JPA Repositories with custom queries
- Service: Business logic implementation
- Main: Spring Boot application entry point

### 📌 Highlights
- Clean separation of concerns using MVC pattern
- Efficient database operations using JPQL
- Real-world use case: inventory and expiry management in medical stores