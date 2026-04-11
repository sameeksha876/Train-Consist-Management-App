package test;

import main.Bogie;
import main.UseCase13TrainConsistMgmt;
import org.junit.jupiter.api.Test;
import main.InvalidCapacityException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase13TrainConsistMgmtTest {

    @Test
    void testLoopFilteringLogic() throws InvalidCapacityException{
        UseCase13TrainConsistMgmt obj = new UseCase13TrainConsistMgmt();

        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 72),
                new Bogie("AC Chair", 54)
        );

        assertEquals(1, obj.filterUsingLoop(bogies).size());
    }

    @Test
    void testStreamFilteringLogic() throws InvalidCapacityException{
        UseCase13TrainConsistMgmt obj = new UseCase13TrainConsistMgmt();

        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 72),
                new Bogie("AC Chair", 54)
        );

        assertEquals(1, obj.filterUsingStream(bogies).size());
    }

    @Test
    void testLoopAndStreamResultsMatch() throws InvalidCapacityException{
        UseCase13TrainConsistMgmt obj = new UseCase13TrainConsistMgmt();

        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 72),
                new Bogie("AC Chair", 54),
                new Bogie("First Class", 80)
        );

        assertEquals(
                obj.filterUsingLoop(bogies).size(),
                obj.filterUsingStream(bogies).size()
        );
    }

    @Test
    void testExecutionTimeMeasurement() throws InvalidCapacityException{
        UseCase13TrainConsistMgmt obj = new UseCase13TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));

        assertTrue(obj.measureLoopTime(bogies) > 0);
        assertTrue(obj.measureStreamTime(bogies) > 0);
    }

    @Test
    void testLargeDatasetProcessing() throws InvalidCapacityException{
        UseCase13TrainConsistMgmt obj = new UseCase13TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            bogies.add(new Bogie("Sleeper", i));
        }

        assertNotNull(obj.filterUsingStream(bogies));
    }
}