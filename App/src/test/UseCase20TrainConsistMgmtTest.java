package test;

import main.UseCase20TrainConsistMgmt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase20TrainConsistMgmtTest {

    @Test
    void testSearch_ThrowsExceptionWhenEmpty() {
        UseCase20TrainConsistMgmt obj = new UseCase20TrainConsistMgmt();

        String[] arr = {};

        assertThrows(IllegalStateException.class, () -> {
            obj.searchBogieId(arr, "BG101");
        });
    }

    @Test
    void testSearch_AllowsSearchWhenDataExists() {
        UseCase20TrainConsistMgmt obj = new UseCase20TrainConsistMgmt();

        String[] arr = {"BG101","BG205"};

        assertDoesNotThrow(() -> obj.searchBogieId(arr, "BG101"));
    }

    @Test
    void testSearch_BogieFoundAfterValidation() {
        UseCase20TrainConsistMgmt obj = new UseCase20TrainConsistMgmt();

        String[] arr = {"BG101","BG205","BG309"};

        assertTrue(obj.searchBogieId(arr, "BG205"));
    }

    @Test
    void testSearch_BogieNotFoundAfterValidation() {
        UseCase20TrainConsistMgmt obj = new UseCase20TrainConsistMgmt();

        String[] arr = {"BG101","BG205","BG309"};

        assertFalse(obj.searchBogieId(arr, "BG999"));
    }

    @Test
    void testSearch_SingleElementValidCase() {
        UseCase20TrainConsistMgmt obj = new UseCase20TrainConsistMgmt();

        String[] arr = {"BG101"};

        assertTrue(obj.searchBogieId(arr, "BG101"));
    }
}