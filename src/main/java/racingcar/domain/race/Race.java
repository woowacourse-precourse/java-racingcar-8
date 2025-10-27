package racingcar.domain.race;

import racingcar.domain.car.Car;
import racingcar.domain.car.CarName;
import racingcar.domain.race.judge.WinnerJudge;
import racingcar.domain.race.strategy.MoveStrategy;
import racingcar.dto.CarStatus;
import racingcar.dto.RoundResult;
import racingcar.dto.WinnerResult;
import racingcar.exception.ErrorMessage;
import racingcar.provider.NumberProvider;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Race {
    private final List<Car> cars;
    private final WinnerJudge winnerJudge;
    private final NumberProvider numberProvider;
    private final MoveStrategy<Integer> moveStrategy;

    private Race(List<Car> cars, WinnerJudge winnerJudge, NumberProvider numberProvider, MoveStrategy<Integer> moveStrategy) {
        this.cars = cars;
        this.winnerJudge = winnerJudge;
        this.numberProvider = numberProvider;
        this.moveStrategy = moveStrategy;
    }

    public static Race create(List<CarName> names, WinnerJudge winnerJudge, NumberProvider numberProvider, MoveStrategy<Integer> moveStrategy) {
        validateDuplicate(names);
        List<Car> cars = names.stream()
                .map(name -> Car.create(name.toString()))
                .toList();
        return new Race(cars, winnerJudge, numberProvider, moveStrategy);
    }

    public WinnerResult findWinners() {
        List<Car> winners = winnerJudge.findWinners(cars);
        return new WinnerResult(winners.stream()
                .map(car -> car.carName().toString())
                .toList());
    }

    public Race playRound() {
        List<Car> movedCars = cars.stream()
                .map(car -> {
                    int number = numberProvider.generate();
                    int movement = moveStrategy.decideMovement(number);
                    return car.movePosition(movement);
                })
                .toList();
        return new Race(movedCars, winnerJudge, numberProvider, moveStrategy);
    }

    public RoundResult toRoundResult() {
        return new RoundResult(cars.stream()
                .map(car -> new CarStatus(car.carName().toString(), car.position().value()))
                .toList());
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
