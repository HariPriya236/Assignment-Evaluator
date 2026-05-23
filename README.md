# AI-Assisted Student Assignment Evaluation System

## Project Overview

The AI-Assisted Student Assignment Evaluation System is a web-based application developed to simplify and automate the process of assignment submission and evaluation. The system allows students to submit assignments online while teachers can evaluate submissions efficiently through a centralized platform.

The project reduces manual workload, improves evaluation accuracy, and provides a digital learning environment for academic institutions.

---

# Features

* Student Registration and Login
* Assignment Submission System
* Teacher Evaluation Module
* Automatic Assignment Scoring
* Database Integration
* Simple and User-Friendly Interface
* GitHub Version Control Support
* Performance Tracking (Future Enhancement)
* Plagiarism Detection (Future Enhancement)

---

# Technologies Used

* HTML
* CSS
* JavaScript
* Java
* Java Servlet
* JDBC
* MySQL
* Apache Tomcat
* Git & GitHub
* Visual Studio Code

---

# Project Structure

Assignment-Evaluation-System
│
├── src
│   ├── DBConnection.java
│   ├── SubmitServlet.java
│   └── EvaluationEngine.java
│
├── webapp
│   ├── register.html
│   ├── submit.html
│   └── style.css
│
├── database
│   └── schema.sql
│
└── README.md

---

# How to Run the Project

## Step 1: Setup Database

1. Open MySQL Workbench
2. Create database:

CREATE DATABASE assignment_system;
USE assignment_system;

3. Create table:

CREATE TABLE submissions (
submission_id INT AUTO_INCREMENT PRIMARY KEY,
student_id INT,
assignment_id INT,
answer TEXT
);

---

## Step 2: Configure Backend

Update database credentials in DBConnection.java

jdbc:mysql://localhost:3306/assignment_system

---

## Step 3: Run Apache Tomcat

1. Configure Apache Tomcat server
2. Deploy the project
3. Start the server

---

## Step 4: Open in Browser

[http://localhost:8080/Assignment-Evaluation-System/submit.html](http://localhost:8080/Assignment-Evaluation-System/submit.html)

---

# Project Workflow

Student → Submit Assignment
↓
Frontend (HTML Form)
↓
Java Servlet Backend
↓
MySQL Database
↓
Assignment Stored Successfully

---

# Future Enhancements

* AI-Based Evaluation
* NLP-Based Answer Checking
* Plagiarism Detection
* Teacher Dashboard
* Student Performance Analytics
* PDF Upload Support
* Cloud Deployment

---

# Advantages

* Reduces Manual Work
* Faster Evaluation Process
* Digital Assignment Management
* Easy Data Storage
* Simple and Efficient System

---



# Conclusion

The Student Assignment Evaluation System provides a smart and efficient solution for handling assignment submissions and evaluation digitally. The project demonstrates the integration of frontend, backend, and database technologies in a real-world educational application.
