# School Management System

It was my Java project for 2nd year 2nd semester, where I built a Java Swing desktop application for managing common school operations such as:

- Student add/update/delete flows
- Teacher and student views
- Marks management
- Fee management and fee history
- Login/signup/forgot-password authentication screens
- Routine display fetched from a JSON API

The source code is in [src](src) and uses the package namespace:

- `School.Management.System`

## Tech Stack

- Java (Swing/AWT UI)
- JDBC + MySQL
- Gson (JSON parsing)
- iText (PDF generation)
- rs2xml (ResultSet-to-table utility)

## Project Structure

- [src/School/Management/System](src/School/Management/System): Java source files
- [src/icon](src/icon): UI images/icons loaded at runtime
- [mysql-connector-j-8.1.0.jar](mysql-connector-j-8.1.0.jar): MySQL JDBC driver
- [gson-2.10.1.jar](gson-2.10.1.jar): Gson library
- [itext.jar](itext.jar): iText PDF library
- [rs2xml.jar](rs2xml.jar): DbUtils helpers

## Required Imports (External)

These imports in your code require external JARs:

- `import com.mysql.cj.*` -> from [mysql-connector-j-8.1.0.jar](mysql-connector-j-8.1.0.jar)
- `import com.google.gson.*` -> from [gson-2.10.1.jar](gson-2.10.1.jar)
- `import com.itextpdf.*` -> from [itext.jar](itext.jar)
- `import net.proteanit.sql.*` -> from [rs2xml.jar](rs2xml.jar)

## Prerequisites

1. Install JDK 8+ (JDK 17 recommended).
2. Install and run MySQL Server.
3. Create database and required tables (for example database name used in code: `schoolms`).
4. Update DB credentials in [src/School/Management/System/connect.java](src/School/Management/System/connect.java) as needed.

Current connection in code:

- URL: `jdbc:mysql://localhost:3306/schoolms`
- User: `root`
- Password: configured directly in code

## How To Run (Windows, Command Line)

Run from project root folder.

### 1) Compile

```powershell
javac -cp ".;mysql-connector-j-8.1.0.jar;gson-2.10.1.jar;itext.jar;rs2xml.jar" -d out src/School/Management/System/*.java
```

### 2) Start application

The common entry point is the login screen class:

```powershell
java -cp ".;out;src;mysql-connector-j-8.1.0.jar;gson-2.10.1.jar;itext.jar;rs2xml.jar" School.Management.System.login
```

## Run in IntelliJ IDEA

1. Open the project.
2. Add the 4 JAR files above as project/module dependencies.
3. Set main class to `School.Management.System.login`.
4. Run.

## Notes

- Keep [src/icon](src/icon) in the repository because classes load resources such as `icon/login.gif`.
- Do not commit generated output directories like `out/`.
- Do not commit local IDE state folders such as `.idea/` (except shared settings, if needed).
