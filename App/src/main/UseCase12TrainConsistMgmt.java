package main;

import java.util.List;

public class UseCase12TrainConsistMgmt {

    public boolean isTrainSafe(List<GoodsBogie> bogies) {

        return bogies.stream().allMatch(b ->
                !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum")
        );
    }
}