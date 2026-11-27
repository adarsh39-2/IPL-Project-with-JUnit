import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class WinAcrossAllSeasonTest {

    // Test 1: Multiple teams winning matches
    @Test
    void testWinAcrossAllSeason() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2015, "Chennai", "2015-04-02", "MI", "RCB", "MI", "bat", "normal", "Player B", "RCB"));

        matches.add(new Match(3, 2016, "Delhi", "2016-04-03", "CSK", "RCB", "RCB", "field", "normal", "Player C", "MI"));

        // Act
        Map<String, Integer> result = testQuestions.winacrossAllSeason(matches);

        // Assert
        assertEquals(2, result.get("MI"));
        assertEquals(1, result.get("RCB"));
        assertEquals(2, result.size());
    }

    // Test 2: Empty match list
    @Test
    void testWinAcrossAllSeasonWithEmptyList() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        // Act
        Map<String, Integer> result = testQuestions.winacrossAllSeason(matches);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // Test 3: Only one team wins all matches
    @Test
    void testWinAcrossAllSeasonWithSingleWinningTeam() {

        // Arrange
        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2015, "Delhi", "2015-04-02", "MI", "RCB", "RCB", "bat", "normal", "Player B", "MI"));

        matches.add(new Match(3, 2016, "Chennai", "2016-04-03", "CSK", "RCB", "RCB", "field", "normal", "Player C", "MI"));

        // Act
        Map<String, Integer> result = testQuestions.winacrossAllSeason(matches);

        // Assert
        assertEquals(3, result.get("MI"));
        assertEquals(1, result.size());
    }
}