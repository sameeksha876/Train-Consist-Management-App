package main;

public class UseCase18TrainConsistMgmt {

    public boolean searchBogieId(String[] bogieIds, String key) {

        for (String id : bogieIds) {

            if (id.equals(key)) {
                return true; // found
            }
        }

        return false; // not found
    }
}