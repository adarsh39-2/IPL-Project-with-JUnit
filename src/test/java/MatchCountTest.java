import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class MatchCountTest {

    @Test
    void testMatchesPerSeason() {

        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2015, "Delhi", "2015-04-02", "DC", "RCB", "RCB", "bat", "normal", "Player B", "DC"));

        matches.add(new Match(3, 2016, "Mumbai", "2016-04-03", "MI", "KKR", "KKR", "field", "normal", "Player C", "MI"));

        Map<Integer, Integer> result = testQuestions.matchesPerSeason(matches);

        assertEquals(2, result.get(2015));
        assertEquals(1, result.get(2016));
        assertEquals(2, result.size());
    }

    // Test 2: Empty match list
    @Test
    void testMatchesPerSeasonWithEmptyList() {

        ArrayList<Match> matches = new ArrayList<>();

        Map<Integer, Integer> result = testQuestions.matchesPerSeason(matches);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // Test 3: Matches from only one season
    @Test
    void testMatchesPerSeasonWithSingleSeason() {

        ArrayList<Match> matches = new ArrayList<>();

        matches.add(new Match(1, 2015, "Mumbai", "2015-04-01", "MI", "CSK", "CSK", "field", "normal", "Player A", "MI"));

        matches.add(new Match(2, 2015, "Delhi", "2015-04-02", "DC", "RCB", "RCB", "bat", "normal", "Player B", "DC"));

        matches.add(new Match(3, 2015, "Chennai", "2015-04-03", "CSK", "KKR", "KKR", "field", "normal", "Player C", "CSK"));

        Map<Integer, Integer> result = testQuestions.matchesPerSeason(matches);

        assertEquals(3, result.get(2015));
        assertEquals(1, result.size());
    }

}

