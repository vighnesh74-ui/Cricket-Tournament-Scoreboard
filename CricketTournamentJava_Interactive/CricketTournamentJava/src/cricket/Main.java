package cricket;

import java.util.Scanner;

public class Main {
    private static final int MAX_TEAMS = 10;
    private static Scanner input = new Scanner(System.in);
    private static Tournament tournament = new Tournament();
    private static Team[] teams = new Team[MAX_TEAMS];
    private static int teamCount = 0;
    private static int matchNumber = 1;

    public static void main(String[] args) {
        int choice;
        System.out.println("=== CRICKET TOURNAMENT SCOREBOARD & POINTS TABLE ===");
        do {
            System.out.println("1. Add team  2. List teams  3. Record match  4. View points table  5. Exit");
            System.out.print("Choose: ");
            choice = readInt();
            switch (choice) {
                case 1:
                    addTeam();
                    break;
                case 2:
                    listTeams();
                    break;
                case 3:
                    recordMatch();
                    break;
                case 4:
                    tournament.displayPointsTable();
                    break;
                case 5:
                    System.out.println("Tournament session ended.");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1 to 5.");
            }
        } while (choice != 5);
        input.close();
    }

    private static void addTeam() {
        if (teamCount == MAX_TEAMS) {
            System.out.println("Error: Maximum team limit reached.");
            return;
        }
        System.out.print("Team name: ");
        String name = input.nextLine().trim();
        if (name.length() == 0) {
            System.out.println("Error: Team name cannot be empty.");
            return;
        }
        for (int i = 0; i < teamCount; i++) {
            if (teams[i].getName().equalsIgnoreCase(name)) {
                System.out.println("Error: Team already exists: " + name);
                return;
            }
        }
        Team team = new Team(name);
        teams[teamCount] = team;
        teamCount++;
        tournament.addTeam(team);
        System.out.println("Added: " + name);
    }

    private static void listTeams() {
        if (teamCount == 0) {
            System.out.println("No teams added yet.");
            return;
        }
        for (int i = 0; i < teamCount; i++) {
            System.out.println(teams[i].getName());
        }
    }

    private static void recordMatch() {
        if (teamCount < 2) {
            System.out.println("Error: Add at least two teams before recording a match.");
            return;
        }
        System.out.print("Innings overs quota (e.g. 20): ");
        double quota = readDouble();
        if (quota <= 0.0) {
            System.out.println("Error: Overs quota must be greater than zero.");
            return;
        }

        System.out.print("Team A: ");
        Team teamA = findTeam(input.nextLine().trim());
        if (teamA == null) {
            System.out.println("Error: Team not found.");
            return;
        }
        System.out.println("Team A innings:");
        int runsA = readScoreValue("Runs: ");
        int wicketsA = readScoreValue("Wickets: ");
        System.out.print("Overs (e.g. 19.4): ");
        double oversA = readDouble();
        if (!validOvers(oversA, quota)) {
            System.out.println("Error: Overs exceed innings quota.");
            return;
        }
        if (runsA < 0 || wicketsA < 0 || wicketsA > 10) {
            System.out.println("Error: Invalid runs or wickets.");
            return;
        }

        System.out.print("Team B: ");
        Team teamB = findTeam(input.nextLine().trim());
        if (teamB == null || teamB == teamA) {
            System.out.println("Error: Enter a different valid team.");
            return;
        }
        System.out.println("Team B innings:");
        int runsB = readScoreValue("Runs: ");
        int wicketsB = readScoreValue("Wickets: ");
        System.out.print("Overs (e.g. 19.4): ");
        double oversB = readDouble();
        if (!validOvers(oversB, quota)) {
            System.out.println("Error: Overs exceed innings quota.");
            return;
        }
        if (runsB < 0 || wicketsB < 0 || wicketsB > 10) {
            System.out.println("Error: Invalid runs or wickets.");
            return;
        }

        LeagueMatch match = new LeagueMatch(matchNumber, teamA, teamB);
        match.setOversQuota(quota);
        tournament.addMatch(match);
        MatchSimulation simulation = new MatchSimulation(match,
                runsA, wicketsA, oversA, runsB, wicketsB, oversB);
        simulation.start();
        try {
            simulation.join();
        } catch (InterruptedException exception) {
            System.out.println("Match recording interrupted.");
            Thread.currentThread().interrupt();
            return;
        }

        if (match.getResult() == MatchResult.TEAM1_WIN) {
            System.out.println("Result: " + teamA.getName() + " won and received 2 points.");
        } else if (match.getResult() == MatchResult.TEAM2_WIN) {
            System.out.println("Result: " + teamB.getName() + " won and received 2 points.");
        } else if (match.getResult() == MatchResult.TIE) {
            System.out.println("Result: Match tied. Both teams received 1 point.");
        }
        matchNumber++;
    }

    private static Team findTeam(String name) {
        for (int i = 0; i < teamCount; i++) {
            if (teams[i].getName().equalsIgnoreCase(name)) {
                return teams[i];
            }
        }
        return null;
    }

    private static boolean validOvers(double overs, double quota) {
        if (overs <= 0.0 || overs > quota) return false;
        double balls = (overs - (int) overs) * 10.0;
        return balls >= 0.0 && balls <= 5.0;
    }

    private static int readScoreValue(String prompt) {
        System.out.print(prompt);
        return readInt();
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.print("Enter a valid whole number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(input.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
