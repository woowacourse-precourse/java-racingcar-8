package racingcar;

import java.util.List;

public class RaceGame {
    private List<Car> cars;
    private ConsoleOutput output;

    public RaceGame(List<Car> cars, ConsoleOutput output) {
        this.cars = cars;
        this.output = output;
    }

    public void run(int rounds) {
        for (int i = 0; i < rounds; i++) {
            for (Car car : cars) {
                car.move();
                output.printCarStatus(car);
            }

            if (i < rounds - 1) {
                output.printRoundSeparator();
            }
        }
        output.printRoundSeparator();
    }
}
