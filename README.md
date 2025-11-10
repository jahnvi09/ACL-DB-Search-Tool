# ACL-DB-Search-Tool

A Java-based database search tool for querying ACL (Association for Computational Linguistics) publications and authors.

## Requirements

### Software Prerequisites
- **Java Development Kit (JDK)**: JDK 8 or higher
- **Oracle Database**: Access to an Oracle database instance
- **JDBC Driver**: Oracle JDBC driver (ojdbc8.jar or ojdbc17.jar)

### Required JAR Files
This project requires the following JAR files to be in the classpath:
1. **ojdbc17.jar** (or ojdbc8.jar) - Oracle JDBC driver for database connectivity
2. **mybatis-3.5.7.jar** - MyBatis framework for SQL script execution

### Installation Steps

1. **Install Java JDK**
   - Download and install JDK 8 or higher from [Oracle's website](https://www.oracle.com/java/technologies/downloads/)
   - Verify installation: `java -version`

2. **Set up Oracle JDBC Driver**
   - The `ojdbc17.jar` file is included in this repository
   - Alternatively, download from [Oracle's Maven Repository](https://www.oracle.com/database/technologies/appdev/jdbc-downloads.html)

3. **Compile the Java Program**
   ```bash
   javac -cp .:ojdbc17.jar:mybatis-3.5.7.jar Student.java
   ```

4. **Run the Application**
   ```bash
   java -cp .:ojdbc17.jar:mybatis-3.5.7.jar Student
   ```

### Database Setup
- Ensure you have access to an Oracle database instance
- The application will prompt for database credentials upon startup
- The SQL script (`paper.sql`) will be executed to create and populate the necessary tables

## Usage
The application provides an interactive menu with the following options:
1. View table contents
2. Search by PUBLICATIONID
3. Search by one or more attributes
4. Exit

## Project Files
- `Student.java` - Main application file
- `paper.sql` - SQL script to create and populate database tables
- `customerTransactions.js` - Additional transaction handling script
- `ojdbc17.jar` - Oracle JDBC driver
- `mybatis-3.5.7.jar` - MyBatis library for SQL script execution