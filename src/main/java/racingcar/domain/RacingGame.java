package racingcar.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;

    public RacingGame(String[] names) {
        cars = new ArrayList<>();
        for (String name : names) {
            if (name.trim().length() >= 6) {
                throw new IllegalArgumentException("[ERROR] 자동차 이름은 5자 이하만 가능합니다: " + name);
            }
            cars.add(new Car(name));
        }
    }

    public void play(int tryCount) {
        System.out.println("실행 결과");
        for (int i = 0; i < tryCount; i++) {
            playRound();
        }
    }

    private void playRound() {
        for (Car car : cars) {
            car.move();
            car.printMyPosition();
        }
        System.out.println();
    }

    public String[] findWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toArray(String[]::new);
    }
}
