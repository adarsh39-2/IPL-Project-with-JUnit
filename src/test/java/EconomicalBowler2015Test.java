import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class EconomicalBowler2015Test {

    // Test 1: Calculate economy rates for multiple bowlers
    @Test
    void testEconomicalBowler2015() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2016, "Delhi", "2016-04-03", "MI", "RCB", "RCB", "field", "normal", "Player B", "RCB"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        // Bowler A: 4 runs, 1 legal ball
        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler A", 4, 0, 0, 0, 0, 0, 0, 4, null, null));

        // Bowler A: 2 runs, 1 wide
        deliveries.add(new Delivery(1, "MI", "CSK", "Player B", "Bowler A", 2, 2, 2, 0, 0, 0, 0, 0, null, null));

        // Bowler B: 3 runs, 1 legal ball
        deliveries.add(new Delivery(1, "MI", "CSK", "Player C", "Bowler B", 3, 0, 0, 0, 0, 0, 0, 3, null, null));

        // 2016 delivery should be ignored
        deliveries.add(new Delivery(2, "MI", "RCB", "Player D", "Bowler C", 6, 0, 0, 0, 0, 0, 0, 6, null, null));

        // Act
        Map<String, Double> result = testQuestions.economicalBowler2015(matches, deliveries);

        // Assert
        assertEquals(36.0, result.get("Bowler A"), 0.001);
        assertEquals(18.0, result.get("Bowler B"), 0.001);
        assertEquals(2, result.size());
    }

    // Test 2: Empty match and delivery lists
    @Test
    void testEconomicalBowler2015WithEmptyLists() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();
        ArrayList<Delivery> deliveries = new ArrayList<>();

        // Act
        Map<String, Double> result = testQuestions.economicalBowler2015(matches, deliveries);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // Test 3: Only deliveries from 2016
    @Test
    void testEconomicalBowler2015WithOtherSeason() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2016, "Delhi", "2016-04-03", "MI", "RCB", "RCB", "field", "normal", "Player B", "RCB"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        deliveries.add(new Delivery(1, "MI", "RCB", "Player A", "Bowler A", 4, 0, 0, 0, 0, 0, 0, 4, null, null));

        // Act
        Map<String, Double> result = testQuestions.economicalBowler2015(matches, deliveries);

        // Assert
        assertTrue(result.isEmpty());
    }

    // Test 4: Bowler has only wide deliveries
    @Test
    void testEconomicalBowler2015WithNoLegalBalls() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        // Only wide delivery, so there are zero legal balls
        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler A", 2, 2, 2, 0, 0, 0, 0, 0, null, null));

        // Act
        Map<String, Double> result = testQuestions.economicalBowler2015(matches, deliveries);

        // Assert
        assertTrue(result.isEmpty());
    }

    // Test 5: Ignore null and blank bowler names
    @Test
    void testEconomicalBowler2015WithInvalidBowlerNames() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        ArrayList<Delivery> deliveries = new ArrayList<>();

        // Valid bowler
        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler A", 4, 0, 0, 0, 0, 0, 0, 4, null, null));

        // Null bowler name
        deliveries.add(new Delivery(1, "MI", "CSK", "Player B", null, 5, 0, 0, 0, 0, 0, 0, 5, null, null));

        // Blank bowler name
        deliveries.add(new Delivery(1, "MI", "CSK", "Player C", "   ", 6, 0, 0, 0, 0, 0, 0, 6, null, null));

        // Act
        Map<String, Double> result = testQuestions.economicalBowler2015(matches, deliveries);

        // Assert
        assertEquals(24.0, result.get("Bowler A"), 0.001);
        assertEquals(1, result.size());

        assertFalse(result.containsKey(null));
        assertFalse(result.containsKey(""));
    }

}