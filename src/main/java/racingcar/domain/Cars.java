package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {

    private final List<Car> cars;

    private Cars(List<Car> cars) {
        this.cars = cars;
    }

    public static Cars of(List<String> names) {
        return new Cars(names.stream()
                .map(Car::new)
                .toList());
    }

    public Integer carsSize() {
        return cars.size();
    }

    public void roundProcess() {
        cars.forEach(car -> car.goOrStop(RandomNumberFactory.createRandomNumber()));
    }

    public void printCurrent() {
        cars.forEach(Car::printNow);
    }

    public List<Car> judgeWinner() {
        List<Car> winners = new ArrayList<>();
        Integer maxMove = 0;
        cars.forEach(car -> {
            int result = car.compareNow(maxMove);
            if (result == 0) {
                winners.add(car);
            }
            if (result > 0) {
                winners.clear();
                winners.add(car);
            }
        });

        System.out.println("최종 우승자 : " + winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", ")));
        return winners;
    }
}
