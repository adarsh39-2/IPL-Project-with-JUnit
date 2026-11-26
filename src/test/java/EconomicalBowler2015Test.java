import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EconomicalBowler2015Test {

    @Test
    void testEconomicalBowler2015() {

        // Arrange: Create sample match data
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2016, "Delhi", "2016-04-03", "MI", "RCB", "RCB", "field", "normal", "Player B", "RCB"));

        // Arrange: Create sample delivery data
        ArrayList<Delivery> deliveries = new ArrayList<>();

        // Bowler A: 4 runs conceded, 1 legal ball
        deliveries.add(new Delivery(1, "MI", "CSK", "Player A", "Bowler A", 4, 0, 0, 0, 0, 0, 0, 4, null, null));

        // Bowler A: 2 runs conceded, 1 wide (not a legal ball)
        deliveries.add(new Delivery(1, "MI", "CSK", "Player B", "Bowler A", 2, 2, 2, 0, 0, 0, 0, 0, null, null));

        // Bowler B: 3 runs conceded, 1 legal ball
        deliveries.add(new Delivery(1, "MI", "CSK", "Player C", "Bowler B", 3, 0, 0, 0, 0, 0, 0, 3, null, null));

        // This delivery belongs to 2016 and should be ignored
        deliveries.add(new Delivery(2, "MI", "RCB", "Player D", "Bowler C", 6, 0, 0, 0, 0, 0, 0, 6, null, null));

        // Act: Call the actual method
        Map<String, Double> result = testQuestions.economicalBowler2015(matches, deliveries);

        // Assert: Verify expected economy rates
        assertEquals(36.0, result.get("Bowler A"), 0.001);
        assertEquals(18.0, result.get("Bowler B"), 0.001);

        // Only two bowlers should be present
        assertEquals(2, result.size());
    }
}