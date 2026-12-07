package cricket;

public abstract class CricketMatch implements Displayable {
    protected int matchNumber;
    protected Team team1;
    protected Team team2;
    protected Scorecard score1;
    protected Scorecard score2;
    protected MatchStatus status;
    protected MatchResult result;
    protected double oversQuota = 20.0;

    public CricketMatch(int matchNumber, Team team1, Team team2) {
        this.matchNumber = matchNumber;
        this.team1 = team1;
        this.team2 = team2;
        score1 = new Scorecard(team1);
        score2 = new Scorecard(team2);
        status = MatchStatus.SCHEDULED;
    }

    public Scorecard getScore1() {
        return score1;
    }

    public Scorecard getScore2() {
        return score2;
    }

    public void setOversQuota(double oversQuota) {
        this.oversQuota = oversQuota;
    }

    public MatchResult getResult() {
        return result;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public abstract void calculateResult();

    public void display() {
        System.out.println("\nMATCH " + matchNumber + " - " + status);
        score1.display();
        score2.display();
        if (result != null) {
            System.out.println("Result: " + result);
        }
    }
}
