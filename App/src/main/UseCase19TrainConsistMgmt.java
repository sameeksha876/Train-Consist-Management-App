package main;

import java.util.Arrays;

public class UseCase19TrainConsistMgmt {

    public boolean binarySearch(String[] bogieIds, String key) {

        if (bogieIds.length == 0) return false;

        // ensure sorted
        Arrays.sort(bogieIds);

        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int compare = key.compareTo(bogieIds[mid]);

            if (compare == 0) {
                return true; // found
            }
            else if (compare < 0) {
                high = mid - 1; // go left
            }
            else {
                low = mid + 1; // go right
            }
        }

        return false;
    }
}