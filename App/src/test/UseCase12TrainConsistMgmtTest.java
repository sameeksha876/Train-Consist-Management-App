package test;

import main.GoodsBogie;
import main.UseCase12TrainConsistMgmt;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase12TrainConsistMgmtTest {

    @Test
    void testSafety_AllBogiesValid() {
        UseCase12TrainConsistMgmt obj = new UseCase12TrainConsistMgmt();

        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Open", "Coal")
        );

        assertTrue(obj.isTrainSafe(bogies));
    }

    @Test
    void testSafety_CylindricalWithInvalidCargo() {
        UseCase12TrainConsistMgmt obj = new UseCase12TrainConsistMgmt();

        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Coal")
        );

        assertFalse(obj.isTrainSafe(bogies));
    }

    @Test
    void testSafety_NonCylindricalBogiesAllowed() {
        UseCase12TrainConsistMgmt obj = new UseCase12TrainConsistMgmt();

        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Open", "Grain"),
                new GoodsBogie("Box", "Coal")
        );

        assertTrue(obj.isTrainSafe(bogies));
    }

    @Test
    void testSafety_MixedBogiesWithViolation() {
        UseCase12TrainConsistMgmt obj = new UseCase12TrainConsistMgmt();

        List<GoodsBogie> bogies = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Cylindrical", "Coal")
        );

        assertFalse(obj.isTrainSafe(bogies));
    }

    @Test
    void testSafety_EmptyBogieList() {
        UseCase12TrainConsistMgmt obj = new UseCase12TrainConsistMgmt();

        List<GoodsBogie> bogies = new ArrayList<>();

        assertTrue(obj.isTrainSafe(bogies));
    }
}