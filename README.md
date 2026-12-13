Campus Placement Management System (CPMS)

1\. Project Overview



The Campus Placement Management System (CPMS) is a Java \& JDBC console application backed by MySQL that streamlines campus recruitment workflows. It organizes student registration, academic records, company job postings, automated eligibility checks, and placement application tracking using a layered Model–DAO–Main architecture (model/, DAO/, Main.java).





2\. Features

Student Registration \& Profiles: Register students with academic details, marks, and skills.

Admin Management: View registered students, post new job openings with eligibility cutoffs, review applications, update application statuses (PENDING / SELECTED / REJECTED), and view placement summaries.

Student Portal: View profile, browse job drives, check eligibility, apply for jobs, and track application status.

Data Integrity \& Validation: Prevents duplicate applications and validates inputs before persisting records to MySQL.



3\. Tech Stack

Language: Java (JDK 21 / Java SE)

Database Connectivity: JDBC (mysql-connector-j)

Database: MySQL Server

Architecture: Layered OOP (model, DAO, and Main entry point)

IDE: IntelliJ IDEA



4\. Project Structure



src/

└── com/codegnan/app/cpms/

&#x20;   ├── DAO/        # Data Access Objects (JDBC queries \& DB operations)

&#x20;   ├── model/      # Entity/POJO model classes (Student, Job, Application, etc.)

&#x20;   └── Main.java   # Application entry point \& console menu





5\. Setup and Run Commands

Prerequisites

Java Development Kit (JDK 17+ / JDK 21)

MySQL Server

MySQL Connector/J (mysql-connector-j) added to project dependencies/classpath



git clone https://github.com/sumithra-t/Campus\_Placement\_Management\_System.git

cd Campus\_Placement\_Management\_System



Create the MySQL database and tables: Run your SQL schema script in MySQL Workbench or MySQL CLI to create the database (<your\_database\_name>) and tables.

Update database credentials in your database connection configuration (see Section 6).

Run in IntelliJ IDEA: Open the project folder, verify the Project SDK and MySQL Connector JAR in Project Structure → Modules → Dependencies, and run com.codegnan.app.cpms.Main.

Or compile and run via terminal:



cmd



javac -d out -cp ".;<path\_to\_mysql\_connector.jar>" src\\com\\codegnan\\app\\cpms\\model\\\*.java src\\com\\codegnan\\app\\cpms\\dao\\\*.java src\\com\\codegnan\\app\\cpms\\Main.java

java -cp "out;<path\_to\_mysql\_connector.jar>" com.codegnan.app.cpms.Main



6\. Environment Variables \& Configuration Notes



Configure your MySQL connection URL, username, and password before running (either via environment variables or your local DB config/properties file—never commit real passwords to a public repo):



Setting	Example Value	Description

DB\_URL	jdbc:mysql://localhost:3306/<your\_database\_name>	MySQL JDBC connection URL

DB\_USER	root	MySQL username

DB\_PASSWORD	<your\_mysql\_password>	MySQL password (keep private locally)



7\. API / Database Notes

This is a console application (no HTTP REST API endpoints); all operations run through JDBC PreparedStatement queries inside com.codegnan.app.cpms.dao.

Relational MySQL Database: Stores normalized entities for students, semester marks / skills, jobs, and job applications linked via primary and foreign keys with uniqueness/validation constraints.

8\. Team Member Contributions

Tappeta Sumithra (Solo Developer):

Designed the MySQL database schema and JDBC connection layer.

Implemented model entities, DAO CRUD/query operations, and console menu workflows in Main.java.

Handled input validation, eligibility checking, testing, and documentation.



