package cricket;

public class MatchSimulation extends Thread {
    private CricketMatch match;
    private int team1Runs;
    private int team1Wickets;
    private double team1Overs;
    private int team2Runs;
    private int team2Wickets;
    private double team2Overs;

    public MatchSimulation(CricketMatch match,
                           int team1Runs, int team1Wickets, double team1Overs,
                           int team2Runs, int team2Wickets, double team2Overs) {
        super("Match-" + match.getClass().getSimpleName());
        this.match = match;
        this.team1Runs = team1Runs;
        this.team1Wickets = team1Wickets;
        this.team1Overs = team1Overs;
        this.team2Runs = team2Runs;
        this.team2Wickets = team2Wickets;
        this.team2Overs = team2Overs;
    }

    @Override
    public void run() {
        try {
            match.getScore1().setScore(team1Runs, team1Wickets, team1Overs);
            match.getScore2().setScore(team2Runs, team2Wickets, team2Overs);
            match.calculateResult();
        } catch (InvalidScoreException exception) {
            System.out.println("Match simulation error: " + exception.getMessage());
        }
    }
}
