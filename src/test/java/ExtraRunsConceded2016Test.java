import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ExtraRunsConceded2016Test {

    // Test 1: Calculate extra runs conceded by multiple teams
    @Test
    void testExtraRunsConceded2016() {

        // Arrange: Create match data
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2016, "Mumbai", "2016-04-01",
                "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2016, "Delhi", "2016-04-02",
                "DC", "RCB", "RCB", "bat", "normal", "Player B", "RCB"));

        matches.add(new Match(3, 2015, "Chennai", "2015-04-03",
                "CSK", "MI", "MI", "field", "normal", "Player C", "CSK"));

        // Arrange: Create delivery data
        ArrayList<Delivery> deliveries = new ArrayList<>();

        // CSK conceded 5 extra runs
        deliveries.add(new Delivery(1, "MI", "CSK", "Player A",
                "Bowler A", 5, 5, 0, 0, 0, 0, 0, 0, null, null));

        // CSK conceded another 3 extra runs
        deliveries.add(new Delivery(1, "MI", "CSK", "Player B",
                "Bowler B", 3, 3, 0, 0, 0, 0, 0, 0, null, null));

        // RCB conceded 4 extra runs
        deliveries.add(new Delivery(2, "DC", "RCB", "Player C",
                "Bowler C", 4, 4, 0, 0, 0, 0, 0, 0, null, null));

        // 2015 delivery should be ignored
        deliveries.add(new Delivery(3, "CSK", "MI", "Player D",
                "Bowler D", 6, 6, 0, 0, 0, 0, 0, 0, null, null));

        // Act
        Map<String, Integer> result =
                testQuestions.extraRunsConceded2016(matches, deliveries);

        // Assert
        assertEquals(8, result.get("CSK"));
        assertEquals(4, result.get("RCB"));
        assertEquals(2, result.size());
    }

    // Test 2: Empty match and delivery lists
    @Test
    void testExtraRunsConceded2016WithEmptyLists() {

        ArrayList<Match> matches = new ArrayList<>();
        ArrayList<Delivery> deliveries = new ArrayList<>();

        Map<String, Integer> result =
                testQuestions.extraRunsConceded2016(matches, deliveries);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // Test 3: Only deliveries from 2015
    @Test
    void testExtraRunsConceded2016WithOtherSeason() {

        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01",
                "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        deliveries.add(new Delivery(1, "MI", "CSK", "Player A",
                "Bowler A", 5, 5, 0, 0, 0, 0, 0, 0, null, null));

        Map<String, Integer> result =
                testQuestions.extraRunsConceded2016(matches, deliveries);

        assertTrue(result.isEmpty());
    }
}