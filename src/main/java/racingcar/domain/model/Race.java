package racingcar.domain.model;

import camp.nextstep.edu.missionutils.Randoms;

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
        for (int i = 0; i < this.count; i++) {
            race();
        }
    }

    private void race() {
        this.cars.forEach(car -> {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                car.move();
            }
        });
    }
}
