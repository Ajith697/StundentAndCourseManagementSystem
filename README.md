# LearnTrack — Student & Course Management System

A console-based Student & Course Management System built with **Core Java**, demonstrating OOP principles, collections, exception handling, and clean layered architecture.

---

## Class Diagram

```
                    ┌─────────────────────┐
                    │       Person        │
                    │─────────────────────│
                    │ - id: int           │
                    │ - firstName: String │
                    │ - lastName: String  │
                    │ - email: String     │
                    │─────────────────────│
                    │ + getDisplayName()  │
                    └─────────┬───────────┘
                              │  extends
               ┌──────────────┴──────────────┐
               ▼                             ▼
   ┌───────────────────────┐    ┌───────────────────────┐
   │        Student        │    │        Trainer        │
   │───────────────────────│    │───────────────────────│
   │ - batch: String       │    │ - specialization:     │
   │ - active: boolean     │    │     String            │
   │───────────────────────│    │───────────────────────│
   │ + getDisplayName()    │    │ + getDisplayName()    │
   └───────────────────────┘    └───────────────────────┘

   ┌───────────────────────┐    ┌──────────────────────────────┐
   │        Course         │    │          Enrollment          │
   │───────────────────────│    │──────────────────────────────│
   │ - id: int             │    │ - id: int                    │
   │ - courseName: String  │    │ - studentId: int             │
   │ - description: String │    │ - courseId: int              │
   │ - durationInWeeks:int │    │ - enrollmentDate: String     │
   │ - active: boolean     │    │ - status: EnrollmentStatus   │
   └───────────────────────┘    └──────────────────────────────┘

   ┌───────────────────────────────────────────────────────────┐
   │                     Service Layer                        │
   │  StudentService  │  CourseService  │  EnrollmentService  │
   └───────────────────────────────────────────────────────────┘
              │ uses                │ uses              │ uses
   ┌──────────▼──────────┐  ┌──────▼──────┐  ┌────────▼────────┐
   │  StudentRepository  │  │  CourseRepo │  │ EnrollmentRepo  │
   └─────────────────────┘  └────────────-┘  └─────────────────┘

   ┌──────────────────────────────────────────────────────────┐
   │                  Supporting Classes                      │
   │  IdGenerator  │  InputValidator  │  EntityNotFound...   │
   │  InvalidInputException  │  MenuOptions  │  AppConstants  │
   └──────────────────────────────────────────────────────────┘
```

---

## Project Structure

```
OOPsAssignment/
├── src/com/airtribe/learntrack/
│   ├── Main.java                        ← Entry point & console UI
│   ├── entity/
│   │   ├── Person.java                  ← Base class
│   │   ├── Student.java                 ← Extends Person
│   │   ├── Trainer.java                 ← Extends Person (demonstrates inheritance)
│   │   ├── Course.java
│   │   └── Enrollment.java
│   ├── repository/                      ← In-memory data storage (ArrayList)
│   │   ├── StudentRepository.java
│   │   ├── CourseRepository.java
│   │   └── EnrollmentRepository.java
│   ├── service/                         ← Business logic
│   │   ├── StudentService.java
│   │   ├── CourseService.java
│   │   └── EnrollmentService.java
│   ├── exception/
│   │   ├── EntityNotFoundException.java
│   │   └── InvalidInputException.java
│   ├── util/
│   │   ├── IdGenerator.java
│   │   └── InputValidator.java
│   ├── constants/
│   │   ├── AppConstants.java
│   │   └── MenuOptions.java
│   └── enums/
│       ├── EnrollmentStatus.java        ← ACTIVE | COMPLETED | CANCELLED
│       └── CourseStatus.java            ← ACTIVE | INACTIVE
└── docs/
    ├── Setup_Instructions.md
    ├── JVM_Basics.md
    └── Design_Notes.md
```

---

## How to Compile and Run

### Prerequisites
- JDK 17 or later
- Terminal / IDE (IntelliJ IDEA, VS Code, Eclipse)

### Compile (from the `OOPsAssignment` directory)

```bash
find src -name "*.java" -print > sources.txt
javac -d out @sources.txt
```

### Run

```bash
java -cp out com.airtribe.learntrack.Main
```

### Using IntelliJ IDEA
1. Open the `OOPsAssignment` folder as a project.
2. Mark `src` as the **Sources Root** (right-click → Mark Directory as → Sources Root).
3. Run `Main.java`.

---

## Features

| Module              | Actions |
|---------------------|---------|
| **Students**        | Add (with/without email), view all, search by ID, deactivate, update |
| **Courses**         | Add, view all, search by ID, toggle active/inactive |
| **Enrollments**     | Enroll student, view by student, mark completed, cancel |

---

## OOP Concepts Demonstrated

| Concept | Where |
|---------|-------|
| Encapsulation | All entity classes use private fields + getters/setters |
| Inheritance | `Student` and `Trainer` extend `Person` |
| Polymorphism | `getDisplayName()` overridden in `Student` and `Trainer` |
| Constructor overloading | `Student` has constructors with and without email |
| Static members | `IdGenerator` uses static counters and methods |
| Enums | `EnrollmentStatus`, `CourseStatus` |
| Custom exceptions | `EntityNotFoundException`, `InvalidInputException` |
| Collections | `ArrayList` used throughout repositories |



LearnTrack is a focused exercise in building a real-world-style application using only Core Java  
fundamentals. Through this project, several key concepts were put into practice together rather   
than in isolation:

- **Encapsulation** keeps entity state protected and accessible only through controlled           
  interfaces.
- **Inheritance and polymorphism** reduce code duplication and allow the `Person` hierarchy to be
  extended cleanly without touching existing code.
- **Layered architecture** (entity → repository → service → UI) separates concerns so that        
  business logic, data storage, and user interaction each live in their own place — making the code
  easier to read, test, and extend.
- **Custom exceptions** (`EntityNotFoundException`, `InvalidInputException`) replace cryptic      
  crashes with meaningful, user-friendly error messages.
- **Static utility classes** (`IdGenerator`, `InputValidator`) centralise cross-cutting concerns
  so they are written once and reused everywhere.

This project forms a strong foundation. Natural next steps include persisting data to a file or   
database, adding a proper test suite with JUnit, and eventually moving toward a web-based API —
all of which build directly on the patterns established here