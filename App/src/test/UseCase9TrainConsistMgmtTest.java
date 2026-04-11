package test;

import main.Bogie;
import main.UseCase9TrainConsistMgmt;
import org.junit.jupiter.api.Test;
import main.InvalidCapacityException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase9TrainConsistMgmtTest {

    @Test
    void testGrouping_BogiesGroupedByType() throws InvalidCapacityException{

        UseCase9TrainConsistMgmt obj = new UseCase9TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("Sleeper", 70));
        bogies.add(new Bogie("AC Chair", 54));

        Map<String, List<Bogie>> result = obj.groupBogiesByType(bogies);

        assertTrue(result.containsKey("Sleeper"));
        assertEquals(2, result.get("Sleeper").size());
    }

    @Test
    void testGrouping_EmptyBogieList() throws InvalidCapacityException{

        UseCase9TrainConsistMgmt obj = new UseCase9TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();

        Map<String, List<Bogie>> result = obj.groupBogiesByType(bogies);

        assertTrue(result.isEmpty());
    }

    @Test
    void testGrouping_DifferentBogieTypes() throws InvalidCapacityException{

        UseCase9TrainConsistMgmt obj = new UseCase9TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));

        Map<String, List<Bogie>> result = obj.groupBogiesByType(bogies);

        assertEquals(3, result.size());
    }
}