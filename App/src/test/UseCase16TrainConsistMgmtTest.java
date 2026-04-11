package test;

import main.UseCase16TrainConsistMgmt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UseCase16TrainConsistMgmtTest {

    @Test
    void testSort_BasicSorting() {
        UseCase16TrainConsistMgmt obj = new UseCase16TrainConsistMgmt();

        int[] arr = {72, 56, 24, 70, 60};
        int[] result = obj.bubbleSort(arr);

        assertArrayEquals(new int[]{24, 56, 60, 70, 72}, result);
    }

    @Test
    void testSort_AlreadySortedArray() {
        UseCase16TrainConsistMgmt obj = new UseCase16TrainConsistMgmt();

        int[] arr = {24, 56, 60, 70, 72};

        assertArrayEquals(arr, obj.bubbleSort(arr));
    }

    @Test
    void testSort_DuplicateValues() {
        UseCase16TrainConsistMgmt obj = new UseCase16TrainConsistMgmt();

        int[] arr = {72, 56, 56, 24};

        assertArrayEquals(new int[]{24, 56, 56, 72}, obj.bubbleSort(arr));
    }

    @Test
    void testSort_SingleElementArray() {
        UseCase16TrainConsistMgmt obj = new UseCase16TrainConsistMgmt();

        int[] arr = {50};

        assertArrayEquals(new int[]{50}, obj.bubbleSort(arr));
    }

    @Test
    void testSort_AllEqualValues() {
        UseCase16TrainConsistMgmt obj = new UseCase16TrainConsistMgmt();

        int[] arr = {40, 40, 40};

        assertArrayEquals(new int[]{40, 40, 40}, obj.bubbleSort(arr));
    }
}