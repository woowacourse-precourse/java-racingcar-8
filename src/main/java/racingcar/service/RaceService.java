package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.model.Car;

public class RaceService {

    public static final int RANDOM_NUMBER_START_INCLUSIVE = 0;
    public static final int RANDOM_NUMBER_END_INCLUSIVE = 9;
    public static final int MOVE_CONDITION_THRESHOLD = 4;
    public static final String WINNERS_NAME_DELIMITER = ", ";

    private final List<Car> cars;

    public RaceService(List<String> carNames) {
        this.cars = carNames.stream().map(Car::new).toList();
    }

    public void executeRound() {
        for (Car car : cars) {
            if (satisfyMoveCondition()) {
                car.move();
            }
        }
    }

    private boolean satisfyMoveCondition() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_NUMBER_START_INCLUSIVE, RANDOM_NUMBER_END_INCLUSIVE);
        return randomNumber >= MOVE_CONDITION_THRESHOLD;
    }

    public String getResult() {
        return cars.stream()
                .map(Car::getResult)
                .collect(Collectors.joining("\n"));
    }

    public String findWinners() {
        int maxMoveCount = findMaxMoveCount();
        String winnersNames = cars.stream()
                .filter(car -> car.getMoveCount() == maxMoveCount)
                .map(Car::getName)
                .collect(Collectors.joining(WINNERS_NAME_DELIMITER));
        return winnersNames;
    }

    private int findMaxMoveCount() {
        int maxMoveCount = cars.stream()
                .mapToInt(Car::getMoveCount)
                .max()
                .getAsInt();
        return maxMoveCount;
    }
}
