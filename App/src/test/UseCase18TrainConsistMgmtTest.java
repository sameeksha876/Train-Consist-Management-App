package test;

import main.UseCase18TrainConsistMgmt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase18TrainConsistMgmtTest {

    @Test
    void testSearch_BogieFound() {
        UseCase18TrainConsistMgmt obj = new UseCase18TrainConsistMgmt();

        String[] arr = {"BG101","BG205","BG309","BG412","BG550"};

        assertTrue(obj.searchBogieId(arr, "BG309"));
    }

    @Test
    void testSearch_BogieNotFound() {
        UseCase18TrainConsistMgmt obj = new UseCase18TrainConsistMgmt();

        String[] arr = {"BG101","BG205","BG309","BG412","BG550"};

        assertFalse(obj.searchBogieId(arr, "BG999"));
    }

    @Test
    void testSearch_FirstElementMatch() {
        UseCase18TrainConsistMgmt obj = new UseCase18TrainConsistMgmt();

        String[] arr = {"BG101","BG205","BG309","BG412","BG550"};

        assertTrue(obj.searchBogieId(arr, "BG101"));
    }

    @Test
    void testSearch_LastElementMatch() {
        UseCase18TrainConsistMgmt obj = new UseCase18TrainConsistMgmt();

        String[] arr = {"BG101","BG205","BG309","BG412","BG550"};

        assertTrue(obj.searchBogieId(arr, "BG550"));
    }

    @Test
    void testSearch_SingleElementArray() {
        UseCase18TrainConsistMgmt obj = new UseCase18TrainConsistMgmt();

        String[] arr = {"BG101"};

        assertTrue(obj.searchBogieId(arr, "BG101"));
    }
}