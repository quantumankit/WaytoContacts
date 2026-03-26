# 📇 Smart Contacts

A powerful **Contact Management System** built using **Spring Boot, JPA, MySQL, and Spring Security**.  
This application allows users to securely store, manage, and organize their personal and professional contacts.

---

## 🚀 Overview

**Smart Contacts** is designed to simplify contact management with a clean backend architecture and secure authentication system.  
It provides an efficient way to perform CRUD operations on contacts while ensuring data privacy and scalability.

---

## ✨ Features

- 🔐 Secure Authentication & Authorization  
- 👤 User Registration & Login  
- 📇 Add, Update, Delete Contacts  
- 🔍 Search & Filter Contacts  
- 📂 Organized Contact Management  
- 🛡️ Secure Backend with Spring Security  
- ⚡ RESTful API Architecture  

---

## 🛠️ Tech Stack

- **Backend:** Spring Boot  
- **Database:** MySQL  
- **ORM:** Spring Data JPA  
- **Security:** Spring Security  
- **Build Tool:** Maven  
- **Utilities:** Lombok  

---

## 📂 Project Structure


src/
├── controller/ # API endpoints
├── service/ # Business logic
├── repository/ # Database operations
├── entity/ # JPA entities
├── config/ # Security & configuration
└── util/ # Helper classes


---

## ⚙️ Installation & Setup

### 1️⃣ Clone the repository


git clone https://github.com/ankitraj805173/WaytoContacts.git

cd WaytoContacts


---

### 2️⃣ Configure Database

Update `application.properties`:


spring.datasource.url=jdbc:mysql://localhost:3306/smart_contacts
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


---

### 3️⃣ Run the Application


mvn clean install
mvn spring-boot:run


---

## 🔑 Authentication

This project uses secure login system via Spring Security.

👉 After login, users can access and manage their contacts securely.

---

## 📡 API Endpoints (Sample)

| Method | Endpoint | Description |
|--------|---------|------------|
| POST   | /auth/register | Register user |
| POST   | /auth/login    | Login user |
| GET    | /contacts      | Get all contacts |
| POST   | /contacts      | Add contact |
| PUT    | /contacts/{id} | Update contact |
| DELETE | /contacts/{id} | Delete contact |

---

## 📈 Future Enhancements

- 📱 Frontend UI (React / Angular)  
- ☁️ Cloud Deployment (AWS / Docker)  
- 📊 Dashboard & Analytics  
- 🔔 Notifications  
- 📷 Contact profile image upload  

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repository  
2. Create a new branch  
3. Commit your changes  
4. Push and open a Pull Request  

---

## 📄 License

This project is licensed under the **MIT License**.

---

## 👨‍💻 Author

**Ankit Kumar**  
🔗 GitHub: https://github.com/ankitraj805173  

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!
