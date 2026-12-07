package cricket;

public class Tournament {
    private static final int MAX_TEAMS = 10;
    private static final int MAX_MATCHES = 20;

    private Team[] teams;
    private CricketMatch[] matches;
    private int teamCount;
    private int matchCount;

    public Tournament() {
        teams = new Team[MAX_TEAMS];
        matches = new CricketMatch[MAX_MATCHES];
        teamCount = 0;
        matchCount = 0;
    }

    public void addTeam(Team team) {
        if (teamCount < MAX_TEAMS) {
            teams[teamCount] = team;
            teamCount++;
        } else {
            System.out.println("Team limit reached.");
        }
    }

    public void addMatch(CricketMatch match) {
        if (matchCount < MAX_MATCHES) {
            matches[matchCount] = match;
            matchCount++;
        } else {
            System.out.println("Match limit reached.");
        }
    }

    public void displayMatches() {
        for (int i = 0; i < matchCount; i++) {
            matches[i].display();
        }
    }

    public void displayPointsTable() {
        PointsTable table = new PointsTable(teams, teamCount);
        table.display();
    }
}
