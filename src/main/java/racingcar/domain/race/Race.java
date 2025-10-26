package racingcar.domain.race;

import racingcar.domain.car.Car;
import racingcar.domain.car.CarName;
import racingcar.domain.race.judge.WinnerJudge;
import racingcar.exception.ErrorMessage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Race {
    private final List<Car> cars;
    private final WinnerJudge winnerJudge;

    private Race(List<Car> cars, WinnerJudge winnerJudge) {
        this.cars = cars;
        this.winnerJudge = winnerJudge;
    }

    public static Race create(List<CarName> names, WinnerJudge winnerJudge) {
        validateDuplicate(names);
        List<Car> cars = names.stream()
                .map(name -> Car.create(name.toString()))
                .toList();
        return new Race(cars, winnerJudge);
    }

    public List<Car> findWinners() {
        return winnerJudge.findWinners(cars);
    }

    private static void validateDuplicate(List<CarName> names) {
        Set<String> uniqueNames = new HashSet<>();
        for (CarName name : names) {
            if (!uniqueNames.add(name.toString())) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_RACE_CAR_NAME_DUPLICATE.toString());
            }
        }
    }
}
