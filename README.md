# Library System
> A console-based Library Management System built with **Java 21** using a clean **Layered Architecture**, **SQLite** for persistent storage, and modern Java features like **Stream API**, **Generics**, **Optional**, and **Functional Interfaces**.
 
---
## Demo Video

[![Watch Video](https://img.youtube.com/vi/iygQuq2VtW8/0.jpg)](https://www.youtube.com/watch?v=iygQuq2VtW8)
## Architecture — Layered Architecture

>The project strictly follows a **4-Layer Architecture**, ensuring a clean **Separation of Concerns** between the UI, business logic, data access, and data models.

![LayeredArch](https://herbertograca.com/wp-content/uploads/2017/07/1980s-90s-layered-architecture.png)


## File Structure

```
LibrarySystem/
│
├── src/
│   └── main/java/
│       │
│       ├── models/                        
│       │   └── Book.java
│       │   └── Transaction.java                  
│       │
│       ├── interfaces/                   
│       │   └── BookValidator.java       
│       │
│       ├── services/                     
│       │   └── LibraryService.java       
│       │
│       ├── repository/                    
│       │   └── BookRepository.java        
│       │   └── DatabaseConfig.java
│       │
│       ├── exceptions/                   
│       │   ├── BookNotFoundException.java      
│       │   ├── BookNotAvailableException.java  
│       │   └── InvalidISBNException.java       
│       │
│       ├── presentation/                 
│       │   └── ConsoleMenu.java           
│       │
│       ├── org.example/ 
│       │   └── Main.java
│
├── library.db                            
├── pom.xml                               
└── README.md
```

---

## Technologies Used

| Technology                | Version      | Purpose                                          |
|---------------------------|--------------|--------------------------------------------------|
| **Java**                  | 21           | Core language                                    |
| **SQLite JDBC**           | `3.45.2.0`   | Lightweight embedded relational database driver  |
| **JDBC**                  | Standard     | Java Database Connectivity for SQL execution     |
| **SLF4J Simple**          | `1.7.36`     | Lightweight logging for JDBC internals           |
| **Maven**                 | 3.x          | Build tool & dependency management               |
| **Stream API**            | Java 8+      | Filtering, mapping, and processing collections   |
| **Generics**              | Java 5+      | Type-safe `Book<T>` model                        |
| **Optional\<T\>**         | Java 8+      | Null-safe return values from repository          |
| **Functional Interfaces** | Java 8+      | `BookValidator` for lambda-based validation      |
 
---

## How to Build and Run

### Prerequisites
- JDK 21 or higher
- Maven

### Clone and Build

```bash
git clone https://github.com/0xbelal/Library-System.git
cd LibrarySystem
```

###  Running Application

- using Maven (recommended) 
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="org.example.Main"
```