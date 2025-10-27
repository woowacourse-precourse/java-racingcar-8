package racingcar.domain.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.io.Output;
import racingcar.util.RaceConstant;

import java.util.List;

public class Race {

    private Race() {}

    private Race(List<Car> cars, int count) {
        this.cars = cars;
        this.count = count;
    }

    private List<Car> cars;

    private int count;

    public List<Car> getCars() {
        return cars;
    }

    public static Race create(List<String> carNames, int count) {
        return new Race(
            carNames.stream()
                .map(Car::create)
                .toList(),
            count
        );
    }

    public void start() {
        Output.printMessage(RaceConstant.RESULT_MESSAGE);
        for (int i = 0; i < this.count; i++) {
            race();
        }
    }

    public List<Car> getWinners() {
        int maxPosition = this.cars.stream()
            .mapToInt(Car::getPosition)
            .max()
            .orElse(0);

        return this.cars.stream()
            .filter(car -> car.getPosition() == maxPosition)
            .toList();
    }

    private void race() {
        this.cars.forEach(car -> {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                car.move();
            }
        });

        this.cars.forEach(
            car -> System.out.println(car.getName() + " : " + "-".repeat(Math.max(0, car.getPosition())))
        );
        System.out.println();
    }
}
