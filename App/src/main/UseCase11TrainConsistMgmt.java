package main;

import java.util.regex.Pattern;

public class UseCase11TrainConsistMgmt {

    private static final Pattern TRAIN_PATTERN = Pattern.compile("TRN-\\d{4}");
    private static final Pattern CARGO_PATTERN = Pattern.compile("PET-[A-Z]{2}");

    public boolean isValidTrainId(String trainId) {
        return trainId != null && TRAIN_PATTERN.matcher(trainId).matches();
    }

    public boolean isValidCargoCode(String cargoCode) {
        return cargoCode != null && CARGO_PATTERN.matcher(cargoCode).matches();
    }
}