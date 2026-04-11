package main;

import java.util.List;
import java.util.stream.Collectors;

public class UseCase8TrainConsistMgmt {

    public List<Bogie> filterHighCapacityBogies(List<Bogie> bogies) {

        return bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());
    }
}