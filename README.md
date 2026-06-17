# 📚 Student Assignment Tracker

A clean and intuitive desktop application built with **Java** and **JavaFX** to help students stay on top of their academic workload.

---

## ✨ Features

- 🔐 **Secure Login** — Protected access with username and password
- 📚 **Course Management** — Add and organize multiple courses
- 📝 **Assignment Tracking** — Add assignments with title, description, and deadline
- 📅 **Deadline View** — All deadlines sorted by date for easy planning
- 🔍 **Smart Search** — Search assignments by title or course name
- ✅ **Status Tracking** — Mark assignments as Completed or Pending

---

## 🛠️ Built With

- **Java 21**
- **JavaFX 21**
- **Eclipse IDE**
- **OOP Principles** — Abstraction, Inheritance, Polymorphism, Encapsulation

---

## 🚀 How to Run

### Prerequisites
- Java JDK 21 — [Download](https://adoptium.net)
- JavaFX SDK 21 — [Download](https://gluonhq.com/products/javafx)
- Eclipse IDE — [Download](https://www.eclipse.org/downloads)

### Steps
1. Clone the repository: git clone https://github.com/Aswadkhanofficial/StudentAssignmentTracker.git
2. Open Eclipse → **File → Import → Existing Projects into Workspace**
3. Select the cloned folder → **Finish**
4. Add JavaFX SDK to Build Path
5. Set VM Arguments: --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml
6. Run `App.java`

---

## 📁 Project Structure
src/

├── com.sat.model/

│   ├── Task.java

│   ├── Assignment.java

│   ├── Course.java

│   └── Student.java

├── com.sat.manager/

│   └── AssignmentManager.java

├── com.sat.util/

│   └── InputValidator.java

└── com.sat.ui/

├── App.java

├── LoginController.java

└── MainController.java
---

## 🔑 Demo Login

| Username | Password |
|----------|----------|
| aswad | 1234 |

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
