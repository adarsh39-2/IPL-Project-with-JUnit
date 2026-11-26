public class Delivery {

    private int matchId;
    private String battingTeam;
    private String bowlingTeam;
    private String batsman;
    private String bowler;
    private int totalRuns;
    private int extraRuns;
    private int wideRuns;
    private int byeRuns;
    private int legByeRuns;
    private int noBallRuns;
    private int penaltyRuns;
    private int batsmanRuns;
    private String dismissalKind;
    private String fielder;


    public Delivery(int matchId, String battingTeam, String bowlingTeam, String batsman, String bowler, int totalRuns, int extraRuns, int wideRuns, int byeRuns, int legByeRuns, int noBallRuns, int penaltyRuns, int batsmanRuns, String dismissalKind, String fielder) {

        this.matchId = matchId;
        this.battingTeam = battingTeam;
        this.bowlingTeam = bowlingTeam;
        this.batsman = batsman;
        this.bowler = bowler;
        this.totalRuns = totalRuns;
        this.extraRuns = extraRuns;
        this.wideRuns = wideRuns;
        this.byeRuns = byeRuns;
        this.legByeRuns = legByeRuns;
        this.noBallRuns = noBallRuns;
        this.penaltyRuns = penaltyRuns;
        this.batsmanRuns = batsmanRuns;
        this.dismissalKind = dismissalKind;
        this.fielder = fielder;
    }

    public int getMatchId() {
        return matchId;
    }

    public String getBattingTeam() {
        return battingTeam;
    }

    public String getBowlingTeam() {
        return bowlingTeam;
    }

    public String getBatsman() {
        return batsman;
    }

    public String getBowler() {
        return bowler;
    }

    public int getTotalRuns() {
        return totalRuns;
    }

    public int getExtraRuns() {
        return extraRuns;
    }

    public int getWideRuns() {
        return wideRuns;
    }

    public String getDismissalKind() {
        return dismissalKind;
    }

    public String getFielder() {
        return fielder;
    }

    public int getByeRuns() {
        return byeRuns;
    }

    public int getLegByeRuns() {
        return legByeRuns;
    }

    public int getNoBallRuns() {
        return noBallRuns;
    }

    public int getPenaltyRuns() {
        return penaltyRuns;
    }

    public int getBatsmanRuns() {
        return batsmanRuns;
    }
}