package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.Printer;
import racingcar.domain.RandomNumberGenerator;

import java.util.List;

public class CarRacingService {

    public void moveCars(List<Car> cars, List<Integer> randomNumbers) {

        for (int i = 0; i < cars.size(); i++) {
            if (randomNumbers.get(i) >= 4) {
                cars.get(i).move();
            }
        }
    }

    public void run(List<Car> cars, int n) {
        // Implementation of the racing logic goes here
        System.out.println("실행 결과");
        for (int i = 0; i < n; i++) {
            // Generate random numbers for each car
            List<Integer> randomNumbers = RandomNumberGenerator.generate(cars.size());
            moveCars(cars, randomNumbers);
            // Optionally, print the status of cars after each move

            Printer.printAllCarStatus(cars);
        }

        List<String> winners = getWinners(cars);
        Printer.printWinners(winners);
    }

    public List<String> getWinners(List<Car> cars) {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }
}
