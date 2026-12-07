package cricket;

public class Team extends TournamentMember implements Displayable {
    private int played;
    private int won;
    private int lost;
    private int tied;
    private int points;

    private int totalRunsFor;
    private int totalRunsAgainst;
    private double totalOversFor;
    private double totalOversAgainst;

    public Team(String name) {
        super(name);
        played = 0;
        won = 0;
        lost = 0;
        tied = 0;
        points = 0;
        totalRunsFor = 0;
        totalRunsAgainst = 0;
        totalOversFor = 0.0;
        totalOversAgainst = 0.0;
    }

    public void recordMatch(boolean isWin, boolean isTie,
                            int runsFor, double oversFor,
                            int runsAgainst, double oversAgainst) {
        played++;
        totalRunsFor += runsFor;
        totalRunsAgainst += runsAgainst;
        totalOversFor += oversFor;
        totalOversAgainst += oversAgainst;

        if (isWin) {
            won++;
            points += 2;
        } else if (isTie) {
            tied++;
            points += 1;
        } else {
            lost++;
        }
    }

    public int getPlayed() {
        return played;
    }

    public int getWon() {
        return won;
    }

    public int getLost() {
        return lost;
    }

    public int getTied() {
        return tied;
    }

    public int getPoints() {
        return points;
    }

    public double getNetRunRate() {
        double runRateFor = 0.0;
        double runRateAgainst = 0.0;

        if (totalOversFor > 0.0) {
            runRateFor = totalRunsFor / totalOversFor;
        }
        if (totalOversAgainst > 0.0) {
            runRateAgainst = totalRunsAgainst / totalOversAgainst;
        }
        return runRateFor - runRateAgainst;
    }

    public void displayDetails() {
        System.out.println("Team: " + name);
        System.out.println("Played: " + played + ", Won: " + won
                + ", Lost: " + lost + ", Tied: " + tied
                + ", Points: " + points);
    }

    public void display() {
        displayDetails();
    }
}
