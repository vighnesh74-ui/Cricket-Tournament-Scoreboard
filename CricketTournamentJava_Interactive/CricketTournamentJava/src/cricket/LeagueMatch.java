package cricket;

public class LeagueMatch extends CricketMatch {

    public LeagueMatch(int matchNumber, Team team1, Team team2) {
        super(matchNumber, team1, team2);
    }

    @Override
    public void calculateResult() {
        status = MatchStatus.COMPLETED;

        if (score1.getRuns() > score2.getRuns()) {
            result = MatchResult.TEAM1_WIN;
            team1.recordMatch(true, false, score1.getRuns(), oversQuota,
                    score2.getRuns(), oversQuota);
            team2.recordMatch(false, false, score2.getRuns(), oversQuota,
                    score1.getRuns(), oversQuota);
        } else if (score2.getRuns() > score1.getRuns()) {
            result = MatchResult.TEAM2_WIN;
            team2.recordMatch(true, false, score2.getRuns(), oversQuota,
                    score1.getRuns(), oversQuota);
            team1.recordMatch(false, false, score1.getRuns(), oversQuota,
                    score2.getRuns(), oversQuota);
        } else {
            result = MatchResult.TIE;
            team1.recordMatch(false, true, score1.getRuns(), oversQuota,
                    score2.getRuns(), oversQuota);
            team2.recordMatch(false, true, score2.getRuns(), oversQuota,
                    score1.getRuns(), oversQuota);
        }
    }
}
