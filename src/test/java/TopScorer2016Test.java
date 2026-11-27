import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class TopScorer2016Test {

    // Test 1: Calculate runs scored by multiple batsmen
    @Test
    void testTopScorer2016() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2016, "Mumbai", "2016-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2016, "Delhi", "2016-04-02", "DC", "RCB", "RCB", "bat", "normal", "Player B", "RCB"));

        matches.add(new Match(3, 2015, "Chennai", "2015-04-03", "CSK", "MI", "MI", "field", "normal", "Player C", "CSK"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        // Player A scores 30 + 20 = 50 runs
        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler A", 30, 0, 0, 0, 0, 0, 0, 30, null, null));

        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler B", 20, 0, 0, 0, 0, 0, 0, 20, null, null));

        // Player B scores 40 runs
        deliveries.add(new Delivery(2, "DC", "RCB", "Player B", "Bowler C", 40, 0, 0, 0, 0, 0, 0, 40, null, null));

        // 2015 delivery should be ignored
        deliveries.add(new Delivery(3, "CSK", "MI", "Player C", "Bowler D", 60, 0, 0, 0, 0, 0, 0, 60, null, null));

        // Act
        Map<String, Integer> result = testQuestions.topScorer2016(matches, deliveries);

        // Assert
        assertEquals(50, result.get("Player A"));
        assertEquals(40, result.get("Player B"));
        assertEquals(2, result.size());
    }

    @Test
    void testTopScorer2016WithEmptyLists() {

        ArrayList<Match> matches = new ArrayList<>();
        ArrayList<Delivery> deliveries = new ArrayList<>();

        Map<String, Integer> result = testQuestions.topScorer2016(matches, deliveries);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testTopScorer2016WithOtherSeason() {

        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler A", 50, 0, 0, 0, 0, 0, 0, 50, null, null));

        Map<String, Integer> result = testQuestions.topScorer2016(matches, deliveries);

        assertTrue(result.isEmpty());
    }

    @Test
    void testTopScorer2016WithInvalidBatsmanNames() {

        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2016, "Mumbai", "2016-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler A", 30, 0, 0, 0, 0, 0, 0, 30, null, null));

        deliveries.add(new Delivery(1, "MI", "CSK", null, "Bowler B", 20, 0, 0, 0, 0, 0, 0, 20, null, null));

        deliveries.add(new Delivery(1, "MI", "CSK", "   ", "Bowler C", 10, 0, 0, 0, 0, 0, 0, 10, null, null));

        Map<String, Integer> result = testQuestions.topScorer2016(matches, deliveries);

        assertEquals(30, result.get("Player A"));
        assertEquals(1, result.size());

        assertFalse(result.containsKey(null));
        assertFalse(result.containsKey(""));
    }

}