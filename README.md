# Recruitment Management System

A Java-based recruitment management system generated using UMPLE modeling language.

## Project Structure
```
edu.neu.recruitment/
├── model/
│   ├── person/           # Person hierarchy (Person, Candidate, Employee)
│   ├── employee/         # Employee specializations (HRManager, HiringManager, Interviewer)
│   ├── department/       # Department management
│   ├── job/             # Job posting, Benefits, Requirements
│   ├── application/     # Application management
│   ├── interview/       # Interview types (Phone, Technical, Behavioral)
│   └── offer/           # Offer, Salary, Evaluation
```

## Features

- **Person Management**: Candidates and Employees with role-based specializations
- **Job Posting**: Create and manage job postings with requirements and benefits
- **Application Processing**: Track candidate applications through multiple interview stages
- **Interview Scheduling**: Support for different interview types
- **Offer Management**: Handle salary offers and candidate evaluations

## Technology Stack

- Java
- UMPLE (for model generation)

## Getting Started

### Prerequisites
- Java 8 or higher
- Maven (optional, if using)

### Building the Project
```bash
# If using Maven
mvn clean compile

# If using plain Java
javac -d bin src/**/*.java
```

## Code Generation

This code was generated using UMPLE modeling language.

## Author

CSYE7230 GROUP 1, Northeastern University

## License

MIT