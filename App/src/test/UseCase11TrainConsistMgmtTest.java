package test;

import main.UseCase11TrainConsistMgmt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase11TrainConsistMgmtTest {

    @Test
    void testRegex_ValidTrainID() {
        UseCase11TrainConsistMgmt obj = new UseCase11TrainConsistMgmt();
        assertTrue(obj.isValidTrainId("TRN-1234"));
    }

    @Test
    void testRegex_InvalidTrainIDFormat() {
        UseCase11TrainConsistMgmt obj = new UseCase11TrainConsistMgmt();
        assertFalse(obj.isValidTrainId("TRAIN12"));
        assertFalse(obj.isValidTrainId("TRN12A"));
        assertFalse(obj.isValidTrainId("1234-TRN"));
    }

    @Test
    void testRegex_ValidCargoCode() {
        UseCase11TrainConsistMgmt obj = new UseCase11TrainConsistMgmt();
        assertTrue(obj.isValidCargoCode("PET-AB"));
    }

    @Test
    void testRegex_InvalidCargoCodeFormat() {
        UseCase11TrainConsistMgmt obj = new UseCase11TrainConsistMgmt();
        assertFalse(obj.isValidCargoCode("PET-ab"));
        assertFalse(obj.isValidCargoCode("PET123"));
        assertFalse(obj.isValidCargoCode("AB-PET"));
    }

    @Test
    void testRegex_EmptyInputHandling() {
        UseCase11TrainConsistMgmt obj = new UseCase11TrainConsistMgmt();
        assertFalse(obj.isValidTrainId(""));
        assertFalse(obj.isValidCargoCode(""));
    }
}