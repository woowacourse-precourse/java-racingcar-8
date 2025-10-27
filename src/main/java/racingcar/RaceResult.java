package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RaceResult {

    void print(ArrayList<Car> cars) {
        int maxPoint = cars.stream()
                .mapToInt(Car::getPoint)
                .max()
                .orElse(0);

        List<Car> winners = cars.stream()
                .filter(car -> car.getPoint() == maxPoint)
                .toList();

        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : "+ winnerNames);







    }
}
