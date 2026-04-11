package main;

import java.util.List;

public class UseCase10TrainConsistMgmt {

    public int calculateTotalCapacity(List<Bogie> bogies) {

        return bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);
    }
}