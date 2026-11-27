import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class testQuestions {

    public static ArrayList<Match> loadMatches() throws IOException {

        ArrayList<Match> matches = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/main/resources/matches.csv"))) {

            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                int id = Integer.parseInt(data[0].trim());
                int season = Integer.parseInt(data[1].trim());

                String city = data[2].trim();
                String date = data[3].trim();
                String team1 = data[4].trim();
                String team2 = data[5].trim();
                String tossWinner = data[6].trim();
                String tossDecision = data[7].trim();
                String resultType = data[8].trim();
                String winner = data[10].trim();
                String playerOfMatch = data[13].trim();

                Match match = new Match(id, season, city, date, team1, team2, tossWinner, tossDecision, resultType, playerOfMatch, winner);

                matches.add(match);
            }
        }

        return matches;
    }

    public static ArrayList<Delivery> loadDelivery() throws IOException {
        ArrayList<Delivery> deliveries = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("src/main/resources/deliveries.csv"))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                int matchId = Integer.parseInt(data[0].trim());
                String battingTeam = data[2].trim();
                String bowlingTeam = data[3].trim();
                String batsman = data[6].trim();
                String bowler = data[8].trim();

                int wideRuns = Integer.parseInt(data[10].trim());
                int byeRuns = Integer.parseInt(data[11].trim());
                int legByeRuns = Integer.parseInt(data[12].trim());
                int noBallRuns = Integer.parseInt(data[13].trim());
                int penaltyRuns = Integer.parseInt(data[14].trim());

                int extraRuns = Integer.parseInt(data[16].trim());
                int totalRuns = Integer.parseInt(data[17].trim());
                int batsmanRuns = Integer.parseInt(data[15].trim());
                String dismissalKind = data[19];
                String fielder = data[20];

                Delivery delivery = new Delivery(matchId, battingTeam, bowlingTeam, batsman, bowler, totalRuns, extraRuns, wideRuns, byeRuns, legByeRuns, noBallRuns, penaltyRuns, batsmanRuns, dismissalKind, fielder);

                deliveries.add(delivery);
            }
        }
        return deliveries;
    }


    public static Map<Integer, Integer> matchesPerSeason(ArrayList<Match> matches) {

        Map<Integer, Integer> mpp = new TreeMap<>();

        for (Match m : matches) {

            int season = m.getSeason();

            mpp.put(season, mpp.getOrDefault(season, 0) + 1);
        }

        return mpp;
    }

    public static Map<String, Integer> winacrossAllSeason(ArrayList<Match> matches) {

        Map<String, Integer> map = new TreeMap<>();

        for (Match m : matches) {
            String team = m.getWinner();

            if (team != null && !team.isBlank()) {
                map.put(team, map.getOrDefault(team, 0) + 1);
            }
        }

        return map;
    }

    public static Map<String, Integer> extraRunsConceded2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {

        HashSet<Integer> set = new HashSet<>();

        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                set.add(m.getId());
            }
        }

        HashMap<String, Integer> map = new HashMap<>();

        for (Delivery d : deliveries) {
            if (set.contains(d.getMatchId())) {

                String team = d.getBowlingTeam();
                int extraRuns = d.getExtraRuns();

                if (team == null || team.isBlank() || extraRuns < 0) {
                    continue;
                }

                map.put(team, map.getOrDefault(team, 0) + extraRuns);
            }
        }

        return map;
    }

    public static Map<String, Double> economicalBowler2015(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {

        HashSet<Integer> matchIds = new HashSet<>();

        // Get match IDs from 2015
        for (Match m : matches) {
            if (m.getSeason() == 2015) {
                matchIds.add(m.getId());
            }
        }

        HashMap<String, Integer> concededRuns = new HashMap<>();
        HashMap<String, Integer> legalBalls = new HashMap<>();

        // Calculate runs conceded and legal balls
        for (Delivery d : deliveries) {

            if (matchIds.contains(d.getMatchId())) {

                String bowler = d.getBowler();

                // Ignore null or blank bowler names
                if (bowler == null || bowler.isBlank()) {
                    continue;
                }

                int totalRuns = d.getTotalRuns();
                int byeRuns = d.getByeRuns();
                int legByeRuns = d.getLegByeRuns();
                int penaltyRuns = d.getPenaltyRuns();

                int runsConceded = totalRuns - byeRuns - legByeRuns - penaltyRuns;

                concededRuns.put(bowler, concededRuns.getOrDefault(bowler, 0) + runsConceded);

                int wideRuns = d.getWideRuns();
                int noBallRuns = d.getNoBallRuns();

                if (wideRuns == 0 && noBallRuns == 0) {
                    legalBalls.put(bowler, legalBalls.getOrDefault(bowler, 0) + 1);
                }
            }
        }

        // Calculate economy rate
        HashMap<String, Double> bowlersEconomy = new HashMap<>();

        for (Map.Entry<String, Integer> entry : concededRuns.entrySet()) {

            String bowler = entry.getKey();
            int runs = entry.getValue();

            int balls = legalBalls.getOrDefault(bowler, 0);

            if (balls == 0) {
                continue;
            }

            double economy = (runs * 6.0) / balls;

            bowlersEconomy.put(bowler, economy);
        }

        return bowlersEconomy;
    }

    public static Map<String, Integer> topScorer2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {

        HashSet<Integer> matchIds = new HashSet<>();

        // Get match IDs from 2016
        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchIds.add(m.getId());
            }
        }

        HashMap<String, Integer> batsmanRuns = new HashMap<>();

        // Calculate runs scored by each batsman
        for (Delivery d : deliveries) {

            if (matchIds.contains(d.getMatchId())) {

                String batsman = d.getBatsman();

                if (batsman == null || batsman.isBlank()) {
                    continue;
                }

                int runs = d.getBatsmanRuns();

                batsmanRuns.put(batsman, batsmanRuns.getOrDefault(batsman, 0) + runs);
            }
        }

        return batsmanRuns;
    }

}
