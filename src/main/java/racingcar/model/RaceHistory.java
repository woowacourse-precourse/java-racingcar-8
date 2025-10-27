package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class RaceHistory {

    private final List<List<Car>> raceHistory = new ArrayList<>();

    public void add(List<Car> currentState) {
        raceHistory.add(currentState.stream()
                .map(car -> new Car(car.getName(), car.getPosition()))
                .toList());
    }

    public List<List<Car>> getRaceHistory() {
        return raceHistory;
    }
}
