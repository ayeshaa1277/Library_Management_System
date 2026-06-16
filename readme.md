# Library Management System

A Java Swing-based Library Management System developed using Object-Oriented Programming (OOP) principles. This application allows users to manage books in a library through a clean, intuitive graphical user interface.

## Front Screen

![Library Management System](frontScreen.png)

---

## Features

* **Add Books:** Easily add new books to the library system.
* **Search Books:** Find books instantly using their unique Book ID.
* **Delete Books:** Remove outdated or lost books from the system.
* **Issue Books:** Mark books as issued to library members.
* **Return Books:** Process returns and update book status dynamically.
* **Status Tracking:** View real-time book status (Available / Issued).
* **Robust Exception Handling:** Prevents crashes from invalid or empty user inputs.
* **Responsive GUI:** Built completely using Java Swing components.

---

## Technologies Used

* **Language:** Java
* **Framework:** Java Swing (GUI)
* **Concepts:** Object-Oriented Programming (OOP), Exception Handling, Java Collections Framework (`ArrayList`)
* **IDE/Editor:** VS Code / Eclipse / NetBeans

---

## Project Structure

```text
Library_Management_System/
│
├── Book.java               # Book entity class (Attributes & Properties)
├── Library.java            # Business logic (Management engine)
├── LibraryGUI.java         # User Interface (Java Swing implementation)
├── frontScreen.png         # Application screenshot image
├── README.md               # Project documentation
└── lib/                    # Project dependencies (if any)