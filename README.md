# Military Candidate Screening & Enrollment System

A Java Swing desktop application that automates military recruitment screening. Built in my 3rd semester at COMSATS University Islamabad as an Object-Oriented Programming project.

## Features

- Applicant registration with personal information
- Age validation based on date of birth
- Physical evaluation (height, weight, training years)
- Medical examination (vision, hearing, medical history)
- Intelligence and writing score assessment
- Criminal record verification
- Automatic eligibility decision
- Duplicate candidate detection
- View all registered candidates
- Data saved to file using Java serialization

## OOP Concepts Used

- Interface (`Eligible`) implemented by `PhysicalEvaluation`, `MedicalExamination` and `IntelligenceTest`
- Separate classes for applicant data, file handling and the GUI
- Inheritance (`ScreeningFormGUI extends JFrame`)
- Exception handling for input validation

## Technologies
Java, Java Swing, ArrayList, Serialization, LocalDate / Period
## How to Run
1. Install JDK 8 or later
2. Open `Military Selection Portal/JavaApplication283.java` in NetBeans 
3. Run the file

## Screenshots

See `Result of military portal system.docx` in the project folder.
