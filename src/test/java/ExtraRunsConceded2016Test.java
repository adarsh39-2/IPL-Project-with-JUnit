import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExtraRunsConceded2016Test {

    @Test
    void testExtraRunsConceded2016() {

        // Arrange: Create sample match data
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01",
                "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2016, "Delhi", "2016-04-03",
                "MI", "RCB", "RCB", "field", "normal", "Player B", "RCB"));

        matches.add(new Match(3, 2016, "Mumbai", "2016-04-04",
                "CSK", "MI", "MI", "bat", "normal", "Player C", "CSK"));

        // Arrange: Create sample delivery data
        ArrayList<Delivery> deliveries = new ArrayList<>();

        // Match 2 (2016): RCB conceded 2 extra runs
        deliveries.add(new Delivery(2, "MI", "RCB", "Player A", "Bowler A",
                4, 2, 0, 0, 0, 0, 0, 2, null, null));

        // Match 2 (2016): RCB conceded 1 extra run
        deliveries.add(new Delivery(2, "MI", "RCB", "Player B", "Bowler B",
                5, 1, 0, 0, 0, 0, 0, 4, null, null));

        // Match 3 (2016): MI conceded 1 extra run
        deliveries.add(new Delivery(3, "CSK", "MI", "Player C", "Bowler C",
                6, 1, 0, 0, 0, 0, 0, 5, null, null));

        // Match 1 (2015): This delivery should be ignored
        deliveries.add(new Delivery(1, "MI", "CSK", "Player D", "Bowler D",
                4, 3, 0, 0, 0, 0, 0, 1, null, null));

        // Act: Call the actual method
        Map<String, Integer> result =
                testQuestions.extraRunsConceded2016(matches, deliveries);

        // Assert: Verify expected results
        assertEquals(3, result.get("RCB"));
        assertEquals(1, result.get("MI"));
        assertEquals(2, result.size());
    }
}