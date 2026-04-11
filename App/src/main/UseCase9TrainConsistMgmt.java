package main;

import java.util.*;
import java.util.stream.Collectors;

public class UseCase9TrainConsistMgmt {

    public Map<String, List<Bogie>> groupBogiesByType(List<Bogie> bogies) {

        return bogies.stream()
                .collect(Collectors.groupingBy(b -> b.name));
    }
}