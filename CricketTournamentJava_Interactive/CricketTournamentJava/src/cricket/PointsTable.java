package cricket;

public class PointsTable implements Displayable {
    private Team[] teams;
    private int teamCount;

    public PointsTable(Team[] teams, int teamCount) {
        this.teams = teams;
        this.teamCount = teamCount;
    }

    public void display() {
        // A separate fixed-size array is used; no collection classes.
        Team[] sortedTeams = new Team[teamCount];
        for (int i = 0; i < teamCount; i++) {
            sortedTeams[i] = teams[i];
        }

        // Bubble sort: points first, then Net Run Rate.
        for (int i = 0; i < teamCount - 1; i++) {
            for (int j = 0; j < teamCount - 1 - i; j++) {
                boolean swap = false;
                if (sortedTeams[j].getPoints() < sortedTeams[j + 1].getPoints()) {
                    swap = true;
                } else if (sortedTeams[j].getPoints() == sortedTeams[j + 1].getPoints()
                        && sortedTeams[j].getNetRunRate()
                        < sortedTeams[j + 1].getNetRunRate()) {
                    swap = true;
                }

                if (swap) {
                    Team temp = sortedTeams[j];
                    sortedTeams[j] = sortedTeams[j + 1];
                    sortedTeams[j + 1] = temp;
                }
            }
        }

        System.out.printf("%-20s %3s %3s %3s %3s %6s %8s%n",
                "TEAM", "P", "W", "L", "T", "PTS", "NRR");

        for (int i = 0; i < teamCount; i++) {
            Team team = sortedTeams[i];
            System.out.printf("%-20s %3d %3d %3d %3d %6d %8.3f%n",
                    team.getName(), team.getPlayed(), team.getWon(),
                    team.getLost(), team.getTied(), team.getPoints(),
                    team.getNetRunRate());
        }
    }
}
