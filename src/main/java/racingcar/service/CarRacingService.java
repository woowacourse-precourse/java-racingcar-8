package racingcar.service;

import racingcar.domain.Car;
import racingcar.utils.Printer;
import racingcar.utils.RandomNumberGenerator;

import java.util.List;

public class CarRacingService {

    public void run(List<Car> cars, int trialCount) {
        System.out.println("\n실행 결과");
        repeatRace(cars, trialCount);
        printWinners(cars);
    }

    private void repeatRace(List<Car> cars, int trialCount) {
        for (int i = 0; i < trialCount; i++) {
            for (int j = 0; j < cars.size(); j++) {
                Integer randomNumber = RandomNumberGenerator.generateSingle();
                moveCars(cars.get(j), randomNumber);
            }
            Printer.printAllCarStatus(cars);
        }
    }

    private void moveCars(Car car, Integer randomNumber) {
        moveIfPossible(car, randomNumber);
    }

    private void moveIfPossible(Car car, int randomNumber) {
        if (randomNumber >= 4) {
            car.move();
        }
    }

    private void printWinners(List<Car> cars) {
        List<String> winners = getWinners(cars);
        Printer.printWinners(winners);
    }

    public List<String> getWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        return extractWinners(cars, maxPosition);
    }

    private int findMaxPosition(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private List<String> extractWinners(List<Car> cars, int maxPosition) {
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }
}
