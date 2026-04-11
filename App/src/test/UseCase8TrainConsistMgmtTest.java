package test;

import main.UseCase8TrainConsistMgmt;
import main.Bogie;
import main.InvalidCapacityException;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase8TrainConsistMgmtTest {

    @Test
    void testFilter_CapacityGreaterThanThreshold() throws InvalidCapacityException{

        UseCase8TrainConsistMgmt obj = new UseCase8TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));

        List<Bogie> result = obj.filterHighCapacityBogies(bogies);

        assertEquals(1, result.size());
        assertEquals("Sleeper", result.get(0).name);
    }

    @Test
    void testFilter_NoBogiesMatching() throws InvalidCapacityException{

        UseCase8TrainConsistMgmt obj = new UseCase8TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("AC Chair", 50));
        bogies.add(new Bogie("First Class", 30));

        List<Bogie> result = obj.filterHighCapacityBogies(bogies);

        assertTrue(result.isEmpty());
    }
}