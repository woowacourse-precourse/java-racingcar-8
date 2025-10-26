package racingcar;

import java.util.List;
import java.util.function.IntSupplier;

public class RacingGame {
    private final IntSupplier rng;
    private final List<Car> cars;
    private final int attempts;

    public RacingGame(IntSupplier rng, List<Car> cars, int attempts) {
        this.rng = rng;
        this.cars = cars;
        this.attempts = attempts;
    }

    public int getRandomInt() {
        return rng.getAsInt();
    }

    public void playRound() {
        for (Car car : cars) {
            car.move(getRandomInt());
        }
    }

    public void printRound() {
        for (Car car : cars) {
            car.showDistances();
        }
        System.out.println();
    }

    public void play() {
        System.out.println("\n실행 결과");
        for (int i = 0; i < attempts; i++) {
            playRound();
            printRound();
        }
    }

    public List<String> getWinners() {
        int max = cars.stream().mapToInt(Car::getDistance).max().orElse(0);
        return cars.stream()
                .filter(c -> c.getDistance() == max)
                .map(Car::getName)
                .toList();
    }
}
