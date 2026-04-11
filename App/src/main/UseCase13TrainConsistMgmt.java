package main;

import java.util.*;
import java.util.stream.Collectors;

public class UseCase13TrainConsistMgmt {

    public List<Bogie> filterUsingLoop(List<Bogie> bogies) {
        List<Bogie> result = new ArrayList<>();

        for (Bogie b : bogies) {
            if (b.capacity > 60) {
                result.add(b);
            }
        }

        return result;
    }

    public List<Bogie> filterUsingStream(List<Bogie> bogies) {
        return bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());
    }

    public long measureLoopTime(List<Bogie> bogies) {
        long start = System.nanoTime();

        filterUsingLoop(bogies);

        long end = System.nanoTime();
        return end - start;
    }

    public long measureStreamTime(List<Bogie> bogies) {
        long start = System.nanoTime();

        filterUsingStream(bogies);

        long end = System.nanoTime();
        return end - start;
    }
}