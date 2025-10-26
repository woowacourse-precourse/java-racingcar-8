package racingcar;

import java.util.List;
import java.util.Objects;
import java.util.function.IntSupplier;

import static racingcar.InputHandler.inputName;
import static racingcar.InputHandler.inputNumber;

public class RacingGame {
    private final IntSupplier rng;
    private List<Car> cars;
    private int attempts;

    public RacingGame(IntSupplier rng) {
        this.rng = Objects.requireNonNull(rng);
        this.cars = Car.generateCars(inputName());
        this.attempts = inputNumber();
    }

    public void playRoundAndShowDistance(List<Car> cars) {
        for (Car car : cars) {
            car.move(rng.getAsInt());
            car.showDistances();
        }
        System.out.println();
    }

    public void play() {
        System.out.println("\n실행 결과");
        for (int i = 0; i < attempts; i++) {
            playRoundAndShowDistance(cars);
        }
    }
}
