package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class RaceHistory {

    private final List<Cars> raceHistory = new ArrayList<>();

    public void add(Cars currentState) {
        Cars cars = Cars.fromCars(currentState.getCars());
        raceHistory.add(cars);
    }

    public List<Cars> getRaceHistory() {
        return raceHistory;
    }
}
