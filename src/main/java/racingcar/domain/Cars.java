package racingcar.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.constants.Messages;

public class Cars {
    private static final String CAR_NAMES_DELIMITER = ",";
    private static final int MIN_CAR_COUNT = 2;
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    public static Cars from(String userInput) {
        List<String> nameTokens = Arrays.stream(userInput.split(CAR_NAMES_DELIMITER))
                .map(String::strip)
                .toList();

        validateNameTokens(nameTokens);

        List<Car> cars = new ArrayList<>();
        for (String nameToken : nameTokens) {
            cars.add(new Car(nameToken));
        }

        return new Cars(cars);
    }

    private static void validateNameTokens(List<String> nameTokens) {
        validateNameCount(nameTokens);
        validateDuplicateNames(nameTokens);
    }

    private static void validateNameCount(List<String> nameTokens) {
        if (nameTokens.size() < MIN_CAR_COUNT) {
            throw new IllegalArgumentException(Messages.CARS_COUNT_ERROR.get());
        }
    }

    private static void validateDuplicateNames(List<String> nameTokens) {
        if (hasDuplicate(nameTokens)) {
            throw new IllegalArgumentException(Messages.CARS_NAME_DUPLICATE_ERROR.get());
        }
    }

    private static boolean hasDuplicate(List<String> nameTokens) {
        Set<String> uniqueNames = new HashSet<>(nameTokens);
        return nameTokens.size() != uniqueNames.size();
    }

    public List<Car> asList() {
        return List.copyOf(cars);
    }

    public int getBestScore() {
        int bestScore = Integer.MIN_VALUE;

        for (Car car : cars) {
            int score = car.getLocation();
            if (score > bestScore) {
                bestScore = score;
            }
        }

        return bestScore;
    }

    public Cars findCarsByScore(int bestScore) {
        List<Car> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getLocation() == bestScore) {
                winners.add(car);
            }
        }

        return new Cars(winners);
    }
}
