package test;

import main.Bogie;
import main.UseCase10TrainConsistMgmt;
import org.junit.jupiter.api.Test;
import main.InvalidCapacityException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase10TrainConsistMgmtTest {

    @Test
    void testReduce_TotalSeatCalculation() throws InvalidCapacityException{

        UseCase10TrainConsistMgmt obj = new UseCase10TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));

        int result = obj.calculateTotalCapacity(bogies);

        assertEquals(150, result); // 72 + 54 + 24
    }

    @Test
    void testReduce_EmptyBogieList() throws InvalidCapacityException{

        UseCase10TrainConsistMgmt obj = new UseCase10TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();

        int result = obj.calculateTotalCapacity(bogies);

        assertEquals(0, result);
    }

    @Test
    void testReduce_SingleBogieCapacity() throws InvalidCapacityException{

        UseCase10TrainConsistMgmt obj = new UseCase10TrainConsistMgmt();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));

        int result = obj.calculateTotalCapacity(bogies);

        assertEquals(72, result);
    }
}