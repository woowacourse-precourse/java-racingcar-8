package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Starter {

    // Start
    public void start() {
        String carName = getRacingCarName();
        int tryCount = getTrial();
        List<String> carNames = changeStringToList(carName);
        List<Car> cars = setCars(carNames);

        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            moveCars(cars);
            printCurrentCarPositions(cars);
        }

        int maxPosition = getMaxPosition(cars);
        printWinners(maxPosition, cars);
    }

    public int getMaxPosition(final List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public void moveCars(final List<Car> cars) {
        for (Car car : cars) {
            car.move();
        }
    }

    public List<Car> setCars(final List<String> input) {
        List<Car> cars = new ArrayList<>();
        for (String name : input) {
            cars.add(new Car(name));
        }
        return cars;
    }

    // Input
    public String getRacingCarName() {
        System.out.println(Messages.RACING_CAR_NAME_INPUT.getMessage());
        String inputCarName = Console.readLine();
        validateNameLength(inputCarName);
        return inputCarName;
    }

    public int getTrial() {
        System.out.println(Messages.TRY_COUNT.getMessage());
        String inputTryCount = Console.readLine();
        validateInteger(inputTryCount);
        return Integer.parseInt(inputTryCount);
    }

    public void validateInteger(final String input) {
        try {
            int tryCount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Messages.TRY_COUNT_NUMBER_ONLY.getMessage());
        }
    }

    public void validateNameLength(final String input) {
        List<String> names = changeStringToList(input);
        for (String name : names) {
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException(Messages.ILLEGAL_NAME_LENGTH.getMessage());
            }
        }
    }

    public List<String> changeStringToList(final String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }

    // Output
    public void printCurrentCarPositions(final List<Car> cars) {
        for (Car car : cars) {
            StringBuilder result = new StringBuilder(car.getName() + " : ");
            int carPosition = car.getPosition();
            for (int j = 0; j < carPosition; j++) {
                result.append("-");
            }
            System.out.println(result.toString());
        }
        System.out.println();
    }

    public void printWinners(int maxPosition, final List<Car> cars) {
        List<String> winners = cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
        System.out.print(Messages.WINNER.getMessage());
        System.out.print(String.join(", ", winners));
    }
}
