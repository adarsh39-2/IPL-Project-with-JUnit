import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class WinAcrossAllSeasonTest {

    @Test
    void testWinAcrossAllSeason() {

        // Arrange: Create sample match data
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(
                1, 2015, "Mumbai", "2015-04-01",
                "MI", "CSK", "CSK", "field",
                "normal", "Player A", "MI"
        ));

        matches.add(new Match(
                2, 2015, "Chennai", "2015-04-02",
                "MI", "RCB", "MI", "bat",
                "normal", "Player B", "RCB"
        ));

        matches.add(new Match(
                3, 2016, "Delhi", "2016-04-03",
                "CSK", "RCB", "RCB", "field",
                "normal", "Player C", "MI"
        ));

        // Act: Call the method
        Map<String, Integer> result =
                testQuestions.winacrossAllSeason(matches);

        // Assert: Verify expected results
        assertEquals(2, result.get("MI"));
        assertEquals(1, result.get("RCB"));
        assertEquals(2, result.size());
    }
}