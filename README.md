# Campus Course & Records Manager (CCRM)

## Project Overview
The Campus Course & Records Manager (CCRM) is a console-based Java application designed for an educational institute to manage student and course records. It provides functionalities for student administration, course management, enrollment, grading, and data persistence through file operations. The application is built using Java SE and demonstrates a wide range of core Java concepts, Object-Oriented Programming (OOP) principles, and modern Java APIs.

***
## How to Run

### Prerequisites
* Java Development Kit (JDK) 17 or higher.

### Compilation & Execution
1.  **Open a terminal** and navigate to the project's root directory.
2.  **Compile the source code**. This command compiles all necessary files and places the output `.class` files into a `bin` directory.
    ```bash
    javac -d bin src/edu/ccrm/cli/CrmApplication.java
    ```
3.  **Run the application**. This command executes the main method.
    ```bash
    java -cp bin edu.ccrm.cli.CrmApplication
    ```

### Notes on Enabling Assertions
To run the program with assertions enabled for internal checks and validations, use the `-ea` flag. This is useful for catching potential logic errors during development.
```bash
java -ea -cp bin edu.ccrm.cli.CrmApplication
```

***
## Usage
Once the application is running, you will be presented with a menu of options. To use the application, enter the number corresponding to your desired action and press Enter.

* **To add a new student**: Enter `1` and follow the prompts for ID, name, email, and registration number.
* **To enroll a student**: Enter `5`, provide the student's registration number, and then the course code.
* **To create a backup**: Enter `8`. The application will create a timestamped backup folder.
* **To exit the application**: Enter `0`.

***
## Java Platform Information

### Evolution of Java
* **1995**: Java 1.0 is released by Sun Microsystems.
* **2004**: Java 5 (J2SE 5.0) introduces major features like Generics, Enums, and Annotations.
* **2014**: Java 8 is released, a revolutionary version that brings Lambda Expressions, the Stream API, and a new Date/Time API.
* **2018**: Java 11 becomes the second Long-Term Support (LTS) release, solidifying features from versions 9 and 10.
* **2021**: Java 17, the next LTS release, brings further performance improvements and language enhancements.

### Java Editions: SE vs. ME vs. EE

| Feature           | Java SE (Standard Edition)                            | Java ME (Micro Edition)                          | Java EE (Enterprise Edition)                             |
| ----------------- | ----------------------------------------------------- | ------------------------------------------------ | -------------------------------------------------------- |
| **Target** | Desktop, server, and console applications             | Resource-constrained devices (e.g., old mobiles) | Large-scale, distributed enterprise applications       |
| **Core API** | The core Java programming platform (JDK, JRE)         | A subset of the Java SE API                      | Builds on Java SE with additional APIs for web services  |
| **Example Use** | This CCRM project, desktop GUI apps                   | Smart cards, embedded systems                    | Banking applications, e-commerce websites              |

### Java Architecture: JDK, JRE, & JVM
* **JVM (Java Virtual Machine)**: An abstract machine that provides the runtime environment for Java bytecode. It is the component that makes Java platform-independent.
* **JRE (Java Runtime Environment)**: The software package that contains the JVM, standard libraries, and other components needed to *run* Java applications.
* **JDK (Java Development Kit)**: The complete development kit for Java programmers. It includes everything in the JRE, plus development tools like the compiler (`javac`) and debugger.

**Interaction**: A developer writes `.java` source code, uses the **JDK** to compile it into `.class` bytecode, and then the **JRE** provides the **JVM** to execute that bytecode on any machine.

***
## Installation & Setup Screenshots

*[Your screenshot of the 'java -version' command output here]*

*[Your screenshot of the project setup in your IDE here]*

***
## Technology & Concepts Demonstrated

| Concept / Syllabus Topic          | Location in Code (`file:method` or `file`)                |
| --------------------------------- | --------------------------------------------------------- |
| **Packages & Structure** | Entire project structure (`edu.ccrm.*`)        |
| **OOP: Encapsulation** | `domain/Person.java` (private fields with getters)|
| **OOP: Inheritance** | `domain/Student.java` (extends Person)         |
| **OOP: Abstraction** | `domain/Person.java` (abstract class and method)|
| **OOP: Polymorphism** | `domain/Student.java:getDetails()` (overridden method)|
| **Interfaces** | `service/EnrollmentService.java`               |
| **Design Pattern: Singleton** | `config/DataStore.java:getInstance()`          |
| **Design Pattern: Builder** | `domain/Course.java:CourseBuilder`             |
| **Enums (with fields)** | `domain/Grade.java`                            |
| **Custom Exceptions** | `util/DuplicateEnrollmentException.java`       |
| **Exception Handling (try-catch)**| `service/EnrollmentServiceImpl.java:enrollStudent`|
| **Java Stream API (Functional)** | `service/EnrollmentServiceImpl.java:printTranscript`|
| **Lambda Expressions** | Used in Stream API pipelines (e.g., `.filter()`)|
| **Java Date/Time API** | `domain/Enrollment.java` (uses `LocalDate`)     |
| **NIO.2 (File I/O)** | `io/BackupService.java` (uses `Path`, `Files`)|
| **Recursion** | `io/BackupService.java:calculateDirectorySize` |