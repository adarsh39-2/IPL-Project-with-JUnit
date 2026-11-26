public class Match {
    private int id;
    private int season;
    private String city;
    private String date;
    private String team1;
    private String team2;
    private String tossWinner;
    private String tossDecision;
    private String resultType;
    private String playerOfMatch;

    private String winner;

    public Match(int id, int season, String city, String date, String team1, String team2, String tossWinner, String tossDecision, String resultType, String playerOfMatch, String winner) {
        this.id = id;
        this.season = season;
        this.city = city;
        this.date = date;
        this.team1 = team1;
        this.team2 = team2;
        this.tossWinner = tossWinner;
        this.tossDecision = tossDecision;
        this.resultType = resultType;
        this.playerOfMatch = playerOfMatch;
        this.winner = winner;
    }

    public int getId() {
        return id;
    }

    public int getSeason() {
        return season;
    }

    public String getCity() {
        return city;
    }

    public String getDate() {
        return date;
    }

    public String getTeam1() {
        return team1;
    }

    public String getTeam2() {
        return team2;
    }

    public String getTossWinner() {
        return tossWinner;
    }

    public String getTossDecision() {
        return tossDecision;
    }

    public String getResultType() {
        return resultType;
    }

    public String getPlayerOfMatch() {
        return playerOfMatch;
    }

    public String getWinner() {
        return winner;
    }
}