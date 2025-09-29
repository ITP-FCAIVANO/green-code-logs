# Log Analysis Dashboard

## Overview
The Log Analysis Dashboard is a full-stack application designed to analyze and visualize log data. It consists of a Spring Boot backend that loads log entries from a CSV file into an H2 in-memory database and a React frontend that displays the log entries in a user-friendly dashboard.

## Project Structure
The project is organized into two main parts: the backend and the frontend.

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

## Backend Setup
1. Navigate to the `backend` directory.
2. Build the project using Maven:
   ```
   mvn clean install
   ```
3. Run the Spring Boot application:
   ```
   mvn spring-boot:run
   ```
4. The application will load log data from `logs.csv` into the H2 in-memory database.

## Frontend Setup
1. Navigate to the `frontend` directory.
2. Install dependencies using npm:
   ```
   npm install
   ```
3. Start the React application:
   ```
   npm start
   ```
4. Access the dashboard at `http://localhost:3000`.

## Features
- Load log entries from a CSV file.
- Display log entries in a dashboard format.
- Filter and analyze log data.

## Contributing
Contributions are welcome! Please submit a pull request or open an issue for any enhancements or bug fixes.

## License
This project is licensed under the MIT License.