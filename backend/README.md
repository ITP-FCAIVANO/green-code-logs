# Log Analysis Dashboard Backend

## Overview
The Log Analysis Dashboard is a full-stack application designed to analyze log data. The backend is built using Spring Boot and utilizes an H2 in-memory database to store log entries loaded from a CSV file.

## Project Structure
```
log-analysis-dashboard
├── backend
│   ├── src
│   │   ├── main
│   │   │   ├── java
│   │   │   │   └── com
│   │   │   │       └── example
│   │   │   │           └── loganalysis
│   │   │   │               ├── LogAnalysisDashboardApplication.java
│   │   │   │               ├── controller
│   │   │   │               │   └── LogController.java
│   │   │   │               ├── model
│   │   │   │               │   └── LogEntry.java
│   │   │   │               ├── repository
│   │   │   │               │   └── LogRepository.java
│   │   │   │               └── service
│   │   │   │                   └── LogService.java
│   │   │   └── resources
│   │   │       ├── application.properties
│   │   │       └── logs.csv
│   │   └── test
│   │       └── java
│   │           └── com
│   │               └── example
│   │                   └── loganalysis
│   │                       └── LogAnalysisDashboardApplicationTests.java
│   ├── pom.xml
│   └── README.md
├── frontend
│   ├── src
│   │   ├── components
│   │   │   └── LogDashboard.jsx
│   │   ├── App.jsx
│   │   └── index.js
│   ├── package.json
│   └── README.md
└── README.md
```

## Setup Instructions

1. **Clone the Repository**
   ```
   git clone <repository-url>
   cd log-analysis-dashboard/backend
   ```

2. **Build the Project**
   Use Maven to build the project:
   ```
   mvn clean install
   ```

3. **Run the Application**
   Start the Spring Boot application:
   ```
   mvn spring-boot:run
   ```

4. **Access the Application**
   The application will be available at `http://localhost:8080`. You can access the log entries through the defined endpoints in the `LogController`.

## Features
- Load log data from a CSV file into an H2 in-memory database.
- Retrieve log entries via RESTful API.
- Simple and efficient log analysis capabilities.

## Dependencies
The backend uses the following key dependencies:
- Spring Boot Starter Web
- Spring Data JPA
- H2 Database

## Testing
Unit tests are included in the `src/test` directory to ensure the application functions as expected. You can run the tests using:
```
mvn test
```

## License
This project is licensed under the MIT License.