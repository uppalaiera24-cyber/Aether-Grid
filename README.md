# AETHERGRID
### Carbon-Aware AI Workload & Infrastructure Management System

AetherGrid is a Java-based, database-driven workload and infrastructure management system designed to organise, schedule, and execute AI workloads across compute infrastructure while considering resource availability and electricity grid conditions.

The system uses rule-based scheduling decisions to manage workloads efficiently, monitor infrastructure resources, and support energy-aware execution.

---

## 1. Problem Statement

AI workloads such as model training, inference, and data processing require significant computational resources, including CPU, RAM, and GPU. Managing multiple workloads efficiently becomes challenging when compute resources are limited and electricity prices and carbon intensity fluctuate.

Traditional workload management approaches may overlook resource availability, execution priorities, deadlines, and environmental conditions.

AetherGrid addresses this problem through a centralised Java-based system that manages workload submission, scheduling, resource allocation, execution tracking, energy monitoring, and sustainability reporting.

The intended users include administrators and infrastructure or workload operators who need to monitor and manage compute workloads.

## 2. Project Objectives and Scope

### Objectives

- Provide a centralized platform for submitting and managing AI workloads.
- Organize workloads according to priority and scheduling policies.
- Allocate CPU, RAM, and GPU resources based on compute-node availability.
- Make workload execution decisions using deadlines, electricity prices, carbon intensity, and renewable energy availability.
- Support concurrent workload execution using Java multithreading.
- Maintain execution records and workload status through database persistence.
- Monitor energy and grid conditions.
- Generate analytics and sustainability reports.
- Provide a modular and maintainable Java application.

### Project Scope

AetherGrid currently includes six major functional modules:

1. **Workload Management:** Submit, view, inspect, cancel, and import workloads.
2. **Infrastructure & Compute Topology:** Manage compute nodes and their available resources.
3. **Dispatch & Execution Engine:** Schedule workloads, make execution decisions, allocate resources, and track execution.
4. **Energy & Grid Telemetry:** Record and monitor electricity prices, carbon intensity, and renewable energy availability.
5. **Analytics & Sustainability Reports:** Analyze workload information and generate reports.
6. **Account & Session Settings:** Provide role selection and session-related options.

The application is currently a console-based prototype. Actual AI model training and inference are outside its current execution scope; workload execution is simulated.

## 3. Project Design & Prototype

### Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Object-Oriented Programming | Modular application design |
| JDBC | Database connectivity |
| MySQL | Persistent data storage |
| Apache NetBeans | Development environment |
| Git & GitHub | Version control and collaboration |

### Project Architecture

AetherGrid follows a modular monolithic architecture, separating responsibilities into packages.

### Package Structure

```text
AetherGrid/
│
├── src/
│   ├── main/
│   ├── workload/
│   ├── user/
│   ├── infrastructure/
│   ├── resource/
│   ├── scheduling/
│   ├── execution/
│   ├── agent/
│   ├── energy/
│   ├── analytics/
│   ├── reporting/
│   ├── jdbc/
│   └── exceptions/
│
├── nbproject/
├── build.xml
├── README.md
└── workloads.csv
```

### Application Workflow

1. The user selects an application role.
2. The system displays the six-module main menu.
3. Workloads are submitted manually or imported through CSV.
4. Pending workloads are retrieved and sorted using the selected scheduling policy.
5. The Workload Agent evaluates deadlines, priorities, and grid conditions.
6. Suitable compute nodes are identified based on resource availability.
7. Resources are allocated and execution records are created.
8. Eligible workloads execute concurrently using separate Java threads.
9. Synchronization protects shared compute-node resources during allocation and release.
10. Execution status and records are updated in the database.
11. Analytics and sustainability reports provide information about workload activity and energy conditions.

### Scheduling and Decision-Making

The scheduling module supports policy-based workload ordering, including:

- Priority-Based Scheduling
- Deadline-Based Scheduling

The Workload Agent evaluates each workload and produces one of the following decisions:

- `EXECUTE_NOW`
- `WAIT`
- `RESCHEDULE`
- `REJECT`

### Prototype Functionality

The initial working prototype demonstrates:

- Role selection and console-based navigation.
- Workload submission and retrieval.
- Compute-node resource availability checks.
- Scheduling and workload decision-making.
- Resource allocation and release.
- Execution record creation and status updates.
- Concurrent execution using Java threads.
- Workload analytics and report generation.
- Energy and carbon-related data monitoring.

## 4. Integration of Java Course Concepts

AetherGrid integrates important Java programming concepts through its implementation.

### Object-Oriented Programming

- **Encapsulation:** Private attributes with public getter and setter methods.
- **Inheritance:** Specialized workload classes such as `TrainingWorkload` and `InferenceWorkload` extend the abstract `Workload` class.
- **Abstraction:** Abstract classes and methods define common workload behaviour.
- **Polymorphism:** Common workload references support different workload implementations.
- **Interfaces and class-based design:** Responsibilities are separated across application components.
- **Factory Design Pattern:** Scheduling policies can be created through a centralized factory.

### Collections and Generics

- `ArrayList` for storing and processing workloads, compute nodes, and execution records.
- Generic collections for type-safe data handling.
- `Comparator` for workload ordering.
- Java Stream API for filtering, sorting, mapping, and analysing workload data.

### Exception Handling

- `try-catch` blocks for handling runtime and database-related errors.
- Input validation to prevent invalid workload submissions.
- Exception handling for file operations and CSV imports.
- `InterruptedException` handling during concurrent execution.

### JDBC and Database Persistence

- Database connectivity using JDBC.
- `DriverManager` for establishing database connections.
- SQL operations for inserting, retrieving, and updating records.
- Persistent storage of workloads, resource allocations, execution records, and grid conditions.
- Database-backed execution and scheduling records.

### Multithreading and Synchronization

- `Thread` and `Runnable` for concurrent workload execution.
- `start()` to initiate independent execution threads.
- `sleep()` to simulate workload execution time.
- `join()` to wait for execution threads to finish.
- `synchronized` blocks to protect shared compute-node resources.
- Thread interruption handling.

### File Handling

- CSV-based workload import.
- File reading using `BufferedReader` and `FileReader`.
- Report generation using `BufferedWriter` and `FileWriter`.

### Other Java Concepts

- Lambda expressions.
- Functional interfaces.
- Predicates.
- Static methods and variables.
- Constructors and method overloading where applicable.
- Date and time handling using `LocalDateTime`.

## 5. Code Quality, Progress Evidence & Documentation

### Code Quality

AetherGrid follows a modular package structure to separate business logic, database operations, workload processing, scheduling, and execution.

The implementation emphasizes:

- Meaningful class, method, and variable names.
- Encapsulation and separation of responsibilities.
- Reusable service and DAO classes.
- Input validation and exception handling.
- Structured console output.
- Database-backed operations.
- Readable and maintainable Java code.

### Development Environment Setup

**Prerequisites:**

- Java Development Kit (JDK) 25 or higher
- Apache NetBeans IDE
- MySQL Server (8.0 or higher)

**Setup Instructions:**

1. Clone the repository:

   ```bash
   git clone https://github.com/uppalaiera24-cyber/Aether-Grid.git
   ```

2. Open the project in Apache NetBeans.

3. Create the MySQL database:

   ```bash
   mysql -u root -p < aethergridjdbc\ (1).sql
   ```

4. **Configure database credentials:**
   - Copy `db.properties.example` to `db.properties`
   - Edit `db.properties` with your MySQL credentials:
     ```properties
     db.url=jdbc:mysql://localhost:3306/aethergrid_db
     db.username=your_username
     db.password=your_password
     ```
   - **Important:** Never commit `db.properties` to version control. This file is in `.gitignore` for security.

5. Ensure the MySQL JDBC driver (connector) is available in your project libraries.

6. Clean and Build the project in NetBeans.

7. Run `Main.java` to launch AetherGrid.

8. Select your role (Admin, Workload Submitter, or Operations Engineer) and use the console menu to interact with the system.

### Progress Evidence

Project development and progress can be tracked through:

- Working Java source files and package structure.
- MySQL database tables and persistent records.
- Successful project builds in NetBeans.
- GitHub repository and commit history.
- Tested workload submission and retrieval.
- CSV workload import results.
- Resource allocation and execution records.
- Concurrent execution demonstrations.
- Generated workload analytics reports.

### Current Project Status

The core console application and its major modules have been implemented. Workload management, scheduling, infrastructure resource allocation, database connectivity, energy monitoring, analytics, and execution functionality have been developed.

Concurrent workload execution has also been incorporated into the dispatch workflow, with synchronisation to protect shared compute-node resources.

### Pending Work and Future Enhancements

- Improve role-based authentication and authorisation.
- Enhance execution monitoring and failure recovery.
- Implement actual AI workload execution.
- Expand resource optimisation and scheduling strategies.
- Improve analytics and sustainability visualisations.
- Develop a graphical user interface.
- Perform additional integration and stress testing.

---

## Repository

**GitHub:** https://github.com/uppalaiera24-cyber/Aether-Grid

**Project:** AetherGrid – Carbon-Aware AI Workload & Infrastructure Management System

---

*Developed as part of the Programming in Java course (25CSE0202).* 
