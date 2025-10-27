package racingcar.application.required;

import racingcar.domain.Car;

import java.util.List;

public interface RaceProgressPort {
    void onRaceStart();
    void onRaceProgress(List<Car> snapshot);
    void onRaceFinished(List<Car> finalSnapshot);
}