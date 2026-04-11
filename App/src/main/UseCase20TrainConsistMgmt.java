package main;

public class UseCase20TrainConsistMgmt {

    public boolean searchBogieId(String[] bogieIds, String key) {

        // fail-fast check
        if (bogieIds.length == 0) {
            throw new IllegalStateException("No bogies available for search");
        }

        // normal linear search
        for (String id : bogieIds) {
            if (id.equals(key)) {
                return true;
            }
        }

        return false;
    }
}