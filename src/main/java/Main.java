import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<Match> matches = testQuestions.loadMatches();
        ArrayList<Delivery> deliveries = testQuestions.loadDelivery();

        System.out.println("Total Matches Loaded: " + matches.size());
        System.out.println("Total Deliveries Loaded: " + deliveries.size());


//        Question.extraRunConceded2016(matches, deliveries);
//        Question.economicalBowlers2015(matches, deliveries);
//        Question.topScorerAll(deliveries, 10);
//        Question.topScorer2016(matches, deliveries);
//        Question.topScorer2016Team(matches, deliveries);
//        Question.mostCatchesByTeam2016(matches, deliveries);
//        Question.mostSingles2016(matches, deliveries);
//        Question.mostWickets2016(matches, deliveries);
//        Question.bestStrikeRate2016(matches, deliveries);
//        Question.matchesPlayedByTeam(matches);
//        Question.teamMatchesPerSeason(matches);
//        Question.matchesWonByTeam(matches);
//        Question.mostSuccessfulTeam(matches);
//        Question.winningPercentageAllSeason(matches);



//        testQuestions.matchesPerSeason(matches);
//        testQuestions.winacrossAllSeason(matches);
//        testQuestions.extraRunsConceded2016(matches,deliveries);
//        testQuestions.economicalBowler2015(matches,deliveries);

    }
}
