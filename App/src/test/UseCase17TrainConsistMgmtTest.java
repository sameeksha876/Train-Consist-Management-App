package test;

import main.UseCase17TrainConsistMgmt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase17TrainConsistMgmtTest {

    @Test
    void testSort_BasicAlphabeticalSorting() {
        UseCase17TrainConsistMgmt obj = new UseCase17TrainConsistMgmt();

        String[] arr = {"Sleeper","AC Chair","First Class","General","Luxury"};

        assertArrayEquals(
                new String[]{"AC Chair","First Class","General","Luxury","Sleeper"},
                obj.sortBogieNames(arr)
        );
    }

    @Test
    void testSort_UnsortedInput() {
        UseCase17TrainConsistMgmt obj = new UseCase17TrainConsistMgmt();

        String[] arr = {"Luxury","General","Sleeper","AC Chair"};

        assertArrayEquals(
                new String[]{"AC Chair","General","Luxury","Sleeper"},
                obj.sortBogieNames(arr)
        );
    }

    @Test
    void testSort_AlreadySortedArray() {
        UseCase17TrainConsistMgmt obj = new UseCase17TrainConsistMgmt();

        String[] arr = {"AC Chair","First Class","General"};

        assertArrayEquals(arr, obj.sortBogieNames(arr));
    }

    @Test
    void testSort_DuplicateBogieNames() {
        UseCase17TrainConsistMgmt obj = new UseCase17TrainConsistMgmt();

        String[] arr = {"Sleeper","AC Chair","Sleeper","General"};

        assertArrayEquals(
                new String[]{"AC Chair","General","Sleeper","Sleeper"},
                obj.sortBogieNames(arr)
        );
    }

    @Test
    void testSort_SingleElementArray() {
        UseCase17TrainConsistMgmt obj = new UseCase17TrainConsistMgmt();

        String[] arr = {"Sleeper"};

        assertArrayEquals(new String[]{"Sleeper"}, obj.sortBogieNames(arr));
    }
}