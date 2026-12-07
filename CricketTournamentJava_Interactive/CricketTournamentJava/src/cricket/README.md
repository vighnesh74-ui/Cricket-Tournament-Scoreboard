# Cricket Tournament Match Scoreboard & Points Table Engine

## Project type
Console-based Java micro-project. No frameworks, database, or collection classes.

## Requirements
- JDK installed
- Any Java IDE (Eclipse, IntelliJ IDEA, or VS Code with Java support), or command line

## Run using command line
Open a terminal in the project folder and run:

```bash
javac -d out src/cricket/*.java
java -cp out cricket.Main
```

## Project features
1. Stores a fixed number of teams and matches using arrays.
2. Records runs, wickets, and overs for both teams.
3. Calculates the winner or a tie.
4. Awards 2 points for a win, 1 point for a tie, and 0 points for a loss.
5. Calculates a simplified tournament Net Run Rate (total run rate for minus total run rate against).
6. Displays match scorecards and a points table.
7. Demonstrates two match simulations using Java threads.
8. Demonstrates a custom exception for invalid score input.

## Important assumptions
- This is a learning micro-project, not a complete professional cricket scoring system.
- It uses a fixed maximum of 10 teams and 20 matches.
- It models a 20-over match.
- Overs are stored as `double` values. For this project, NRR is calculated using the supplied overs as decimal values; it does not separately convert cricket ball notation such as 19.4 into balls.
- The sample tournament data is written in `Main.java` so the project can run without introducing input-handling topics not explicitly listed in the syllabus.

## Java syllabus mapping

| Module | Concepts used | Source files |
|---|---|---|
| 1 | Variables, arrays, operators, if-else, loops | Team, Scorecard, PointsTable, Tournament |
| 2 | Classes, objects, constructors, methods, overloading, static, final | Team, Scorecard, Tournament |
| 3 | Inheritance, super, overriding, abstract class, interface, package | TournamentMember, Team, CricketMatch, LeagueMatch, Displayable |
| 4 | Custom exception, try-catch, multithreading, start(), join() | InvalidScoreException, Scorecard, MatchSimulation, Main |
| 5 | Enum, values(), valueOf(), wrappers, autoboxing/unboxing, generics | MatchStatus, MatchResult, Main, MatchRecord |

## Files
- `Main.java` - program entry point and sample tournament
- `Team.java` - team details and tournament statistics
- `Scorecard.java` - runs, wickets, overs, and validation
- `CricketMatch.java` - abstract match class
- `LeagueMatch.java` - match-result calculation
- `PointsTable.java` - ranking and points-table display
- `Tournament.java` - fixed-size tournament storage
- `MatchSimulation.java` - thread-based match simulation
- `MatchRecord.java` - generic class with two type parameters
- `MatchStatus.java`, `MatchResult.java` - enumerations
- `InvalidScoreException.java` - user-defined exception
- `Displayable.java`, `TournamentMember.java` - interface and abstract base class
