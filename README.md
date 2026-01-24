🧠 Quiz Portal Application (Java Swing + MySQL)

A desktop-based Quiz Portal application developed using Java (Swing GUI) with MySQL database integration.
The project is built and executed using Eclipse IDE and XAMPP (MySQL server).

This application demonstrates core Java concepts, GUI development, and database connectivity using JDBC.

📌 Project Overview

The Quiz Portal allows users to:

Register with the system

Log in using valid credentials

Read quiz rules before starting

Attempt a multiple-choice quiz

View the final score after submission

This project is intended for academic and learning purposes, not production deployment.

🚀 Features

User Registration & Login

GUI using Java Swing

MySQL database integration via JDBC

Quiz rules screen

Multiple-choice quiz questions

Score calculation at the end

🛠️ Technologies Used
Technology	Purpose
Java	Core programming language
Java Swing	GUI development
MySQL	Database
JDBC	Database connectivity
Eclipse IDE	Development environment
XAMPP	MySQL server
🧑‍💻 Development Environment

IDE: Eclipse

Database Server: XAMPP (MySQL)

JDK Version: JDK 8 or higher

Operating System: Windows (recommended)

📁 Project Structure
Quiz-Portal-main/
│
├── quiz/
│   ├── src/
│   │   └── quiz/
│   │       ├── Login.java
│   │       ├── loginpage.java
│   │       ├── RegistrationForm.java
│   │       ├── Rules.java
│   │       ├── Quiz.java
│   │       ├── create_db.java
│   │       └── create_table.java
│   │
│   └── bin/              # Compiled class files
│
└── README.md

🗄️ Database Configuration (Using XAMPP)
Step 1: Start MySQL Server

Open XAMPP Control Panel

Start MySQL

Step 2: Create Database & Tables

Run the following Java files once from Eclipse:

create_db.java → Creates the database

create_table.java → Creates required tables

Step 3: Database Credentials

Make sure MySQL credentials inside the Java files match your XAMPP configuration:

String url = "jdbc:mysql://localhost:3306/quiz";
String user = "root";
String password = "";


(Default XAMPP setup uses root with no password)

▶️ How to Run the Project in Eclipse

Clone the repository:

git clone https://github.com/your-username/Quiz-Portal.git


Open Eclipse

File → Import → Existing Projects into Workspace

Add MySQL Connector/J (JDBC Driver)

Right-click project → Build Path → Configure Build Path

Add mysql-connector-java.jar

Ensure XAMPP MySQL is running

Run the application:

Execute loginpage.java or Login.java

🧪 Testing Flow

Register a new user

Log in with registered credentials

Read quiz rules

Start the quiz

Submit answers

View score

⚠️ Known Limitations (Honest Section)

This project has intentional simplicity:

❌ Passwords are stored in plain text

❌ Database credentials are hardcoded

❌ No MVC architecture

❌ No admin panel

❌ Questions are static

❌ Desktop-only (not web-based)

This is not production-ready and should not be used for real users.

🔧 Future Enhancements

Implement password hashing (BCrypt)

Use MVC architecture

Store quiz questions dynamically in the database

Add timer-based quizzes

Create admin panel for managing questions

Convert to Web Application (Spring Boot + React)

📜 License

This project is licensed under the MIT License.
Free to use for learning and academic purposes.

👤 Author

Souj
Java Developer (Learning & Practice Project)
