package cricket;

public class Scorecard implements Displayable {
    private Team team;
    private int runs;
    private int wickets;
    private double overs;

    public Scorecard(Team team) {
        this.team = team;
        runs = 0;
        wickets = 0;
        overs = 0.0;
    }

    public void setScore(int runs, int wickets, double overs)
            throws InvalidScoreException {
        if (runs < 0) {
            throw new InvalidScoreException("Runs cannot be negative.");
        }
        if (wickets < 0 || wickets > 10) {
            throw new InvalidScoreException("Wickets must be between 0 and 10.");
        }
        if (overs <= 0.0 || overs > 20.0) {
            throw new InvalidScoreException("Overs must be greater than 0 and at most 20.");
        }

        this.runs = runs;
        this.wickets = wickets;
        this.overs = overs;
    }

    // Overloaded method: accepts an additional note for the scorecard.
    public void setScore(int runs, int wickets, double overs, String note)
            throws InvalidScoreException {
        setScore(runs, wickets, overs);
        System.out.println("Score update for " + team.getName() + ": " + note);
    }

    public Team getTeam() {
        return team;
    }

    public int getRuns() {
        return runs;
    }

    public int getWickets() {
        return wickets;
    }

    public double getOvers() {
        return overs;
    }

    public void display() {
        System.out.println(team.getName() + ": " + runs + "/" + wickets
                + " in " + overs + " overs");
    }
}
