# 📚 Library Management System (LMS)

A console-based Library Management System built in Java using a layered architecture. It supports managing books, members, and borrow/return transactions, with data persisted to local JSON files using the Jackson library.

---

## 🗂️ Project Structure

```
app/src/main/java/org/example/
│
├── App.java                          # Entry point
├── LibraryApp.java                   # Console UI & menu system
│
├── entities/                         # Data models
│   ├── Book.java
│   ├── Member.java
│   └── Transaction.java
│
├── Services/                         # Business logic layer
│   ├── BookServices.java
│   ├── MemberServices.java
│   └── TransactionsServices.java
│
├── repositories/                     # Data access layer (JSON I/O)
│   ├── BooksRepo.java
│   ├── MembersRepo.java
│   └── TransactionsRepo.java
│
├── utilities/
│   └── helpers.java                  # Utility/helper methods
│
└── localDb/                          # JSON flat-file database
    ├── Books.json
    ├── Members.json
    └── Transactions.json
```

---

## ✨ Features

### 📖 Book Management
- Add new books (auto-increments copies if ISBN already exists)
- Search by ISBN, Title, Author, or Category
- View all books or only available ones
- View most popular books (most copies currently borrowed)

### 👤 Member Management
- Register new members with ID, name, email, and phone number
- View all members
- Look up a member by ID and see their borrowing history

### 🔄 Transactions
- **Issue a book** — validates member borrowing limit (max 3), book availability, and creates a transaction with a 14-day due date
- **Return a book** — by Transaction ID; updates book availability and member record
- View active, returned, or overdue transactions
- View full transaction history per member
- Atomic rollback on partial failures (e.g. if saving a transaction fails, book availability and member records are reverted)

### 📊 Reports & Analytics
- Dashboard overview (totals for books, members, active/overdue transactions)
- Books grouped by category
- Most popular books report
- Overdue books report

---

## 🏗️ Architecture

The project follows a clean 3-layer architecture:

| Layer | Package | Responsibility |
|---|---|---|
| **UI** | `org.example` | Console menus, user input/output |
| **Service** | `org.example.Services` | Business logic & validation |
| **Repository** | `org.example.repositories` | JSON file read/write via Jackson |

Data flows: `LibraryApp → Services → Repositories → JSON files`

---

## ⚙️ Prerequisites

- **Java** 11 or higher
- **Gradle** (wrapper included)
- **Jackson Databind** (declared in `build.gradle`)

---

## 🚀 Getting Started

### 1. Clone the repository
```bash
git clone <your-repo-url>
cd LibraryManager
```

### 2. Configure the database paths

The JSON file paths are currently hardcoded in the repository classes. Before running, update the `*_DB_PATH` constants in each repo file to match your local environment:

```java
// BooksRepo.java
private static final String BOOKS_DB_PATH = "path/to/your/localDb/Books.json";

// MembersRepo.java
private static final String MEMBER_DB_PATH = "path/to/your/localDb/Members.json";

// TransactionsRepo.java
private static final String TRANSACTIONS_DB_PATH = "path/to/your/localDb/Transactions.json";
```

> **Tip:** Consider moving these paths to a config file or using relative paths to make the project portable.

### 3. Build and run
```bash
./gradlew run
```

Or build a JAR and run it:
```bash
./gradlew build
java -jar app/build/libs/app.jar
```

---

## 📋 Usage

On startup the main menu is displayed:

```
========================================
    LIBRARY MANAGEMENT SYSTEM
========================================

========== MAIN MENU ==========
1. Book Management
2. Member Management
3. Transactions
4. Reports
0. Exit
```

Navigate using the numbered options. All data is automatically saved to the JSON files after every operation.

### Key Rules
- A member can borrow a **maximum of 3 books** at a time.
- Books are issued for **14 days** from the issue date.
- Transactions are **immutable** — returned transactions remain in history and are never deleted, ensuring a reliable audit trail.
- If a book ISBN already exists in the database, adding it again will **increment the copy count** rather than create a duplicate entry (provided all other fields match).

---

## 🛠️ Dependencies

| Dependency | Purpose |
|---|---|
| `com.fasterxml.jackson.databind` | JSON serialization / deserialization |
| `java.util.UUID` | Generating unique transaction IDs |
| `java.time.LocalDate` | Issue date, due date, and return date handling |

---

## 📄 Data Format

### Books.json
```json
[
  {
    "isbn": "978-0-13-468599-1",
    "title": "Clean Code",
    "author": "Robert Martin",
    "category": "Programming",
    "total_copies": 3,
    "available_copies": 3
  }
]
```

### Members.json
```json
[
  {
    "member_id": "M001",
    "name": "Alice Johnson",
    "email_id": "alice@email.com",
    "phone_no": "9876543210",
    "borrowed_books": []
  }
]
```

### Transactions.json
```json
[
  {
    "transaction_id": "uuid-here",
    "member_id": "M001",
    "isbn": "978-0-13-468599-1",
    "issue_date": "2026-02-11",
    "due_date": "2026-02-25",
    "return_date": null,
    "status": "ACTIVE"
  }
]
```

---

## 🐛 Known Issues / TODOs

- [ ] JSON database paths are hardcoded — should be made configurable (e.g. via `config.properties` or environment variables)
- [ ] No fine/penalty system for overdue books
- [ ] Status comparison is case-sensitive in some places (`"active"` vs `"ACTIVE"`) — should be normalised
- [ ] `helpers.java` class name doesn't follow Java naming conventions (should be `Helpers`)
- [ ] No unit tests yet
- [ ] Member deletion not implemented
- [ ] Book deletion logic exists in `BooksRepo` but is not exposed through the service or UI layer

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add some feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 📝 License

This project is open source and available under the [MIT License](LICENSE).
