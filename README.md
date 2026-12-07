# Cricket Tournament Match Scoreboard & Points Table Engine

## Project Description
The Cricket Tournament Match Scoreboard & Points Table Engine is a Java-based console application developed to manage cricket tournament teams, record match scores, calculate match results, and display the tournament points table.

This project demonstrates Object-Oriented Programming (OOP) concepts using Java.

## Features
- Add new teams to the tournament
- Display the list of participating teams
- Record cricket match scores
- Validate team names and match overs
- Calculate match results
- Maintain team points and statistics
- Display the tournament points table
- Calculate Net Run Rate (NRR)
- Handle invalid inputs and exceptions

## Java Concepts Used
- Classes and Objects
- Constructors and Methods
- Method Overloading
- Inheritance
- Method Overriding
- Abstract Classes
- Interfaces
- Exception Handling
- Multithreading
- Enumerations (Enums)
- Generics
- Arrays and Control Statements

## Technologies Used
- **Programming Language:** Java
- **Interface:** Console-based
- **Data Storage:** Fixed-size arrays
- **IDE:** Any Java-supported IDE

## Project Structure

```text
CricketTournamentJava/
└── src/
    └── cricket/
        ├── Main.java
        ├── Team.java
        ├── Tournament.java
        ├── CricketMatch.java
        ├── LeagueMatch.java
        ├── Scorecard.java
        ├── PointsTable.java
        ├── MatchSimulation.java
        ├── MatchRecord.java
        ├── TournamentMember.java
        ├── Displayable.java
        ├── MatchStatus.java
        ├── MatchResult.java
        └── InvalidScoreException.java
```

## How to Compile and Run

### Step 1: Open PowerShell

Open PowerShell in the project directory.

### Step 2: Navigate to the project folder

```powershell
cd "Folder Path"
```

### Step 3: Compile the Java files

```powershell
javac -d out (Get-ChildItem .\src\cricket\*.java).FullName
```

### Step 4: Run the application

```powershell
java -cp out cricket.Main
```

**Note:** If you are using another computer, change the folder path in Step 2 to the location where you downloaded or extracted the project. Make sure the Java JDK is installed.

## Application Menu

The application provides the following menu options:

1. Add Team
2. List Teams
3. Record Match
4. View Points Table
5. Exit

## Academic Project

**Course:** Object-Oriented Programming with Java  
**Course Code:** 1BCS302  
**Project Type:** Java OOP Micro-Project

Developed using concepts covered in Java Modules 1–5.
