import java.util.*;

public class Question {


    public static void topScorerAll(ArrayList<Delivery> deliveries, int top) {
        HashMap<String, Integer> batsmanRun = new HashMap<>();

        for (Delivery d : deliveries) {
            String batsman = d.getBatsman();
            int runs = d.getBatsmanRuns();
            batsmanRun.put(batsman, batsmanRun.getOrDefault(batsman, 0) + runs);
        }

        ArrayList<Map.Entry<String, Integer>> result = new ArrayList<>(batsmanRun.entrySet());
        result.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        System.out.println("\n----- Top 10 IPL Run Scorers -----");

        for (int i = 0; i <= top; i++) {
            System.out.println(i + 1 + ": " + result.get(i).getKey() + " : " + result.get(i).getValue());
        }

    }

    public static void topScorer2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        HashSet<Integer> matchIds = new HashSet<>();
        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchIds.add(m.getId());
            }
        }
        HashMap<String, Integer> batsmanRun = new HashMap<>();

        for (Delivery d : deliveries) {
            if (matchIds.contains(d.getMatchId())) {
                String batsman = d.getBatsman();
                int runs = d.getBatsmanRuns();

                batsmanRun.put(batsman, batsmanRun.getOrDefault(batsman, 0) + runs);

            }
        }
        ArrayList<Map.Entry<String, Integer>> result = new ArrayList<>(batsmanRun.entrySet());
        result.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));


        System.out.println("\n----- Top 5 Run Scorers in 2016 -----");
        for (Map.Entry<String, Integer> entry : result) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
//        System.out.println("\n----- Top 5 Run Scorers in 2016 -----");
//        for (int i = 0; i < 5; i++) {
//
//            System.out.println(i + 1 + " : " + result.get(i));
//        }

    }

    public static void topScorer2016Team(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        HashSet<Integer> matchIds = new HashSet<>();
        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchIds.add(m.getId());
            }
        }
        HashMap<String, Integer> batsmanRun = new HashMap<>();
        HashMap<String, String> batsmanTeam = new HashMap<>();
        for (Delivery d : deliveries) {
            if (matchIds.contains(d.getMatchId())) {
                String batsman = d.getBatsman();
                int runs = d.getBatsmanRuns();
                String team = d.getBattingTeam();
                batsmanRun.put(batsman, batsmanRun.getOrDefault(batsman, 0) + runs);
                batsmanTeam.put(batsman, team);
            }
        }
        ArrayList<Map.Entry<String, Integer>> result = new ArrayList<>(batsmanRun.entrySet());
        result.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        System.out.println("\n----- Top Run Scorers in 2016 with team -----");

        for (Map.Entry<String, Integer> entry : result) {

            String batsman = entry.getKey();
            int runs = entry.getValue();
            String team = batsmanTeam.get(batsman);

            System.out.println(batsman + " : " + runs + " : " + team);
        }
    }

    public static void mostCatchesByTeam2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        System.out.println("\n----- Most Catches by Team in 2016 -----");
        HashSet<Integer> matchIds = new HashSet<>();
        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchIds.add(m.getId());
            }
        }
        // [team -> [player->catch]]
        HashMap<String, HashMap<String, Integer>> teamCatches = new HashMap<>();

        for (Delivery d : deliveries) {
            if (!matchIds.contains(d.getMatchId())) {
                continue;
            }

            String dismissalKind = d.getDismissalKind();

            if (dismissalKind != null && !dismissalKind.isBlank()) {

                if (dismissalKind.equals("caught")) {
                    String team = d.getBowlingTeam();
                    String fielder = d.getFielder();
                    if (fielder == null || fielder.isBlank()) {
                        continue;
                    }
                    HashMap<String, Integer> playerCatches = teamCatches.getOrDefault(team, new HashMap<>());
                    playerCatches.put(fielder, playerCatches.getOrDefault(fielder, 0) + 1);
                    teamCatches.put(team, playerCatches);
                }
            }
        }

        for (Map.Entry<String, HashMap<String, Integer>> entry : teamCatches.entrySet()) {
            String team = entry.getKey();
            HashMap<String, Integer> playerCatches = entry.getValue();
            int maxCatches = 0;

            for (int x : playerCatches.values()) {
                if (x > maxCatches) {
                    maxCatches = x;
                }
            }
            for (Map.Entry<String, Integer> player : playerCatches.entrySet()) {
                if (player.getValue() == maxCatches) {
                    System.out.println(team + " : " + player.getKey() + " : " + player.getValue());
                }
            }
        }
    }

    public static void mostSingles2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        HashSet<Integer> matchIds = new HashSet<>();
        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchIds.add(m.getId());
            }
        }

        HashMap<String, HashMap<String, Integer>> teamSingles = new HashMap<>();

        for (Delivery d : deliveries) {
            if (!matchIds.contains(d.getMatchId())) {
                continue;
            }

            String batsman = d.getBatsman();
            int runs = d.getBatsmanRuns();
            String team = d.getBattingTeam();

            if (runs == 1) {
                HashMap<String, Integer> playersSingle = teamSingles.getOrDefault(team, new HashMap<>());
                playersSingle.put(batsman, playersSingle.getOrDefault(batsman, 0) + 1);
                teamSingles.put(team, playersSingle);
            }
        }
//          to find maximum singles take which batsman
        for (Map.Entry<String, HashMap<String, Integer>> entry : teamSingles.entrySet()) {

            String team = entry.getKey();
            HashMap<String, Integer> players = entry.getValue();

            int maxSingles = 0;

            // Find maximum singles
            for (int singles : players.values()) {
                if (singles > maxSingles) {
                    maxSingles = singles;
                }
            }

            // Print player(s) with maximum singles
            for (Map.Entry<String, Integer> player : players.entrySet()) {
                if (player.getValue() == maxSingles) {
                    System.out.println(team + " : " + player.getKey() + " : " + player.getValue());
                }
            }

        }
        // if you want to print all players how much takes singles through the season
        for (Map.Entry<String, HashMap<String, Integer>> entry : teamSingles.entrySet()) {

            String team = entry.getKey();
            HashMap<String, Integer> players = entry.getValue();
            ArrayList<Map.Entry<String, Integer>> result = new ArrayList<>(players.entrySet());
            result.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
            System.out.println("\nTeam: " + team);
            for (int i = 0; i < Math.min(10, result.size()); i++) {
                Map.Entry<String, Integer> e = result.get(i);

                System.out.println(e.getKey() + " : " + e.getValue());
            }

        }
    }

    public static void mostWickets2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        HashSet<Integer> matchIds = new HashSet<>();
        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchIds.add(m.getId());
            }
        }

        HashMap<String, HashMap<String, Integer>> teamWickets = new HashMap<>();

        for (Delivery d : deliveries) {

            if (!matchIds.contains(d.getMatchId())) {
                continue;
            }

            String team = d.getBowlingTeam();
            String bowler = d.getBowler();
            String dismissal = d.getDismissalKind();

            if (dismissal != null && !dismissal.isBlank()) {
                if (dismissal.equals("bowled") || dismissal.equals("caught") || dismissal.equals("lbw") || dismissal.equals("stumped") || dismissal.equals("caught and bowled") || dismissal.equals("hit wicket"))
                    ;
                HashMap<String, Integer> players = teamWickets.getOrDefault(team, new HashMap<>());

                players.put(bowler, players.getOrDefault(bowler, 0) + 1);
                teamWickets.put(team, players);
            }
        }

        for (Map.Entry<String, HashMap<String, Integer>> entry : teamWickets.entrySet()) {

            String team = entry.getKey();
            HashMap<String, Integer> players = entry.getValue();

            ArrayList<Map.Entry<String, Integer>> result = new ArrayList<>(players.entrySet());

            result.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

            System.out.println("\nTeam: " + team);
//           if we have to print all bowler wickets from all team
//            for (Map.Entry<String, Integer> player : result) {
//                System.out.println(player.getKey() + " : " + player.getValue());
//            }
            // maximum wickets in a season team wise
            System.out.println(result.get(0));

        }

    }

    public static void bestStrikeRate2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {

        // Step 1: Get match IDs of 2016
        HashSet<Integer> matchIds = new HashSet<>();

        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchIds.add(m.getId());
            }
        }

        // Step 2: Create maps to store runs and balls
        HashMap<String, HashMap<String, Integer>> teamRuns = new HashMap<>();
        HashMap<String, HashMap<String, Integer>> teamBalls = new HashMap<>();

        // Step 3: Count runs and balls faced
        for (Delivery d : deliveries) {

            if (!matchIds.contains(d.getMatchId())) {
                continue;
            }

            String team = d.getBattingTeam();
            String batsman = d.getBatsman();

            int runs = d.getBatsmanRuns();
            int wideRuns = d.getWideRuns();

            // Count batsman runs
            HashMap<String, Integer> playersRuns = teamRuns.getOrDefault(team, new HashMap<>());

            playersRuns.put(batsman, playersRuns.getOrDefault(batsman, 0) + runs);

            teamRuns.put(team, playersRuns);

            // Count balls faced (exclude wides)
            if (wideRuns == 0) {

                HashMap<String, Integer> playersBalls = teamBalls.getOrDefault(team, new HashMap<>());

                playersBalls.put(batsman, playersBalls.getOrDefault(batsman, 0) + 1);

                teamBalls.put(team, playersBalls);
            }
        }
        for (Map.Entry<String, HashMap<String, Integer>> teamEntry : teamRuns.entrySet()) {

            String team = teamEntry.getKey();

            HashMap<String, Integer> playersRuns = teamEntry.getValue();

            HashMap<String, Integer> playersBalls = teamBalls.get(team);

            HashMap<String, Double> strikeRates = new HashMap<>();

            // Calculate strike rate for every player
            for (Map.Entry<String, Integer> playerEntry : playersRuns.entrySet()) {

                String batsman = playerEntry.getKey();
                int runs = playerEntry.getValue();

                int balls = playersBalls.getOrDefault(batsman, 0);

                if (balls == 0) {
                    continue;
                }

                double strikeRate = (runs * 100.0) / balls;

                strikeRates.put(batsman, strikeRate);
            }

            // Find maximum strike rate
            double maxStrikeRate = 0;

            for (double sr : strikeRates.values()) {
                if (sr > maxStrikeRate) {
                    maxStrikeRate = sr;
                }
            }
            // Print player(s) with maximum strike rate
            System.out.println("\nTeam: " + team);

            for (Map.Entry<String, Double> playerEntry : strikeRates.entrySet()) {

                if (Double.compare(playerEntry.getValue(), maxStrikeRate) == 0) {

                    System.out.printf("%s : %.2f%n", playerEntry.getKey(), playerEntry.getValue());
                }
            }
            ArrayList<Map.Entry<String, Double>> result = new ArrayList<>(strikeRates.entrySet());

            result.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

            System.out.println("\nTeam: " + team);


            for (Map.Entry<String, Double> playerEntry : result) {
                System.out.printf("%s : %.2f%n", playerEntry.getKey(), playerEntry.getValue());
            }

            Map.Entry<String, Double> entry = result.get(0);

            System.out.printf("%s : %.2f%n", entry.getKey(), entry.getValue());
        }
    }

    public static void noOfmatchesPerSeason(ArrayList<Match> matches) {
        Map<Integer, Integer> map = new TreeMap<>();
        for (Match m : matches) {
            int season = m.getSeason();
            map.put(season, map.getOrDefault(season, 0) + 1);
        }
        System.out.println("\n----- Matches Played Per Season -----");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void winacrossAllSeason(ArrayList<Match> matches) {
        Map<String, Integer> map = new TreeMap<>();
        for (Match m : matches) {
            String team = m.getWinner();

            if (team != null && !team.isBlank()) {
                map.put(team, map.getOrDefault(team, 0) + 1);
            }
        }
        System.out.println("\n----- Matches Won -----");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void extraRunsConceded2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        HashSet<Integer> set = new HashSet<>();
        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                set.add(m.getId());
            }
        }
        // team -> Conceded Runs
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
        System.out.println("\n----- Extra Runs Conceded in 2016 -----");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void extraRunConceded2016(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        HashSet<Integer> matchId = new HashSet<>();
        HashMap<String, Integer> mpp = new HashMap<>();

        for (Match m : matches) {
            if (m.getSeason() == 2016) {
                matchId.add(m.getId());
            }
        }

        for (Delivery d : deliveries) {
            if (matchId.contains(d.getMatchId())) {
                String bowlingTeam = d.getBowlingTeam();
                int runs = d.getExtraRuns();
                mpp.put(bowlingTeam, mpp.getOrDefault(bowlingTeam, 0) + runs);
            }
        }

        System.out.println("\n----- Extra Runs Conceded in 2016 -----");
        for (Map.Entry<String, Integer> entry : mpp.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void economicalBowlers2015(ArrayList<Match> matches, ArrayList<Delivery> deliveries) {
        HashSet<Integer> matchIds = new HashSet<>();
        for (Match m : matches) {
            if (m.getSeason() == 2015) {
                matchIds.add(m.getId());
            }
        }

        HashMap<String, Integer> bowlerRuns = new HashMap<>();
        HashMap<String, Integer> legalbowls = new HashMap<>();
        for (Delivery d : deliveries) {
            if (!matchIds.contains(d.getMatchId())) {
                continue;
            }
            String bowler = d.getBowler();
            int total = d.getTotalRuns();

            int legBye = d.getLegByeRuns();
            int bye = d.getByeRuns();
            int penality = d.getPenaltyRuns();

            int noball = d.getNoBallRuns();
            int wide = d.getWideRuns();

            int runConceded = total - bye - legBye - penality;

            bowlerRuns.put(bowler, bowlerRuns.getOrDefault(bowler, 0) + runConceded);

            if (wide == 0 && noball == 0) {
                legalbowls.put(bowler, legalbowls.getOrDefault(bowler, 0) + 1);
            }
        }
        HashMap<String, Double> economyBowler = new HashMap<>();
        for (Map.Entry<String, Integer> entry : bowlerRuns.entrySet()) {
            int runs = entry.getValue();
            String bowler = entry.getKey();
            int balls = legalbowls.get(bowler);
            if (balls == 0) {
                continue;
            }

            double economy = (runs * 6.0) / balls;
            economyBowler.put(bowler, economyBowler.getOrDefault(bowler, 0.0) + economy);

        }

        System.out.println("\n-------Top Economical Bowlers in 2015---------------");


        ArrayList<String> bowlers = new ArrayList<>(economyBowler.keySet());
        bowlers.sort((a, b) -> Double.compare(economyBowler.get(a), economyBowler.get(b)));

//        for(Map.Entry<String,Double>entry: economyBowler.entrySet()){
//            System.out.println(entry.getKey() + " : " + entry.getValue() );
//        }

        for (String bowler : bowlers) {
            System.out.printf("%s : %.2f%n", bowler, economyBowler.get(bowler));
        }
    }

    public static Map<String, Integer> matchesPlayedByTeam(ArrayList<Match> matches) {

        Map<String, Integer> matchesPlayed = new HashMap<>();

        for (Match match : matches) {

            String team1 = match.getTeam1();
            String team2 = match.getTeam2();

            matchesPlayed.put(team1, matchesPlayed.getOrDefault(team1, 0) + 1);
            matchesPlayed.put(team2, matchesPlayed.getOrDefault(team2, 0) + 1);
        }

        System.out.println("\n----- Total Matches Played By Each Team -----");

        for (Map.Entry<String, Integer> entry : matchesPlayed.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        return matchesPlayed;
    }

    public static void teamMatchesPerSeason(ArrayList<Match> matches) {

        HashMap<Integer, HashMap<String, Integer>> seasonTeams = new HashMap<>();

        for (Match match : matches) {

            int season = match.getSeason();

            String team1 = match.getTeam1();
            String team2 = match.getTeam2();

            HashMap<String, Integer> teams = seasonTeams.getOrDefault(season, new HashMap<>());

            teams.put(team1, teams.getOrDefault(team1, 0) + 1);
            teams.put(team2, teams.getOrDefault(team2, 0) + 1);

            seasonTeams.put(season, teams);
        }

        System.out.println("\n----- Team Matches Per Season -----");

        for (Map.Entry<Integer, HashMap<String, Integer>> entry : seasonTeams.entrySet()) {

            System.out.println("\nSeason: " + entry.getKey());

            HashMap<String, Integer> teams = entry.getValue();

            for (Map.Entry<String, Integer> team : teams.entrySet()) {
                System.out.println(team.getKey() + " : " + team.getValue());
            }
        }
    }

    public static void matchesWonByTeam(ArrayList<Match> matches) {

        HashMap<String, Integer> teamWins = new HashMap<>();

        for (Match match : matches) {

            String winner = match.getWinner();

            if (winner != null && !winner.isBlank()) {

                teamWins.put(winner, teamWins.getOrDefault(winner, 0) + 1);
            }
        }

        System.out.println("\n----- Matches Won By Each Team -----");

        for (Map.Entry<String, Integer> entry : teamWins.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void mostSuccessfulTeam(ArrayList<Match> matches) {

        HashMap<String, Integer> teamWins = new HashMap<>();

        for (Match match : matches) {

            String winner = match.getWinner();

            if (winner != null && !winner.isBlank()) {

                teamWins.put(winner, teamWins.getOrDefault(winner, 0) + 1);
            }
        }

        int maxWins = 0;

        // Find maximum wins
        for (int wins : teamWins.values()) {

            if (wins > maxWins) {
                maxWins = wins;
            }
        }

        System.out.println("\n----- Most Successful Team -----");

        // Print all teams having maximum wins
        for (Map.Entry<String, Integer> entry : teamWins.entrySet()) {

            if (entry.getValue() == maxWins) {

                System.out.println(entry.getKey() + " : " + maxWins + " wins");
            }
        }
    }

    public static void winningPercentageAllSeason(ArrayList<Match> matches) {

        HashMap<String, Integer> matchesPlayed = new HashMap<>();
        HashMap<String, Integer> teamWins = new HashMap<>();

        // Calculate matches played and wins
        for (Match match : matches) {

            String team1 = match.getTeam1();
            String team2 = match.getTeam2();
            String winner = match.getWinner();

            matchesPlayed.put(team1, matchesPlayed.getOrDefault(team1, 0) + 1);
            matchesPlayed.put(team2, matchesPlayed.getOrDefault(team2, 0) + 1);

            if (winner != null && !winner.isBlank()) {

                teamWins.put(winner, teamWins.getOrDefault(winner, 0) + 1);
            }
        }

        System.out.println("\n----- Winning Percentage -----");

        for (Map.Entry<String, Integer> entry : matchesPlayed.entrySet()) {

            String team = entry.getKey();

            int played = entry.getValue();
            int wins = teamWins.getOrDefault(team, 0);

            double percentage = (double) wins / played * 100;

            System.out.printf("%s : %.2f%%%n", team, percentage);
        }
    }
}
