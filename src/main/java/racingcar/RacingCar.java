package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingCar {
    public static String racing(String[] carNAmes, int tryCount) {
        List<Car> cars = toCars(carNAmes);
        NumberPick picker = new RandomNumber();

        playRounds(cars, tryCount, picker);

        return RacingResult.winners(cars);
    }

    private static List<Car> toCars(String[] names) {
        List<Car> cars = new ArrayList<>();
        for (String raw : names) {
            String name = raw.trim();
            cars.add(new Car(name));
        }
        return cars;
    }

    private static void playRounds(List<Car> cars, int tryCount, NumberPick picker) {
        for (int round = 0; round < tryCount; round++) {
            moveAll(cars, picker);
            RoundProgress.round(cars);
        }
    }

    private static void moveAll(List<Car> cars, NumberPick picker) {
        for (Car car : cars) {
            int r = picker.next();
            car.move(r);
        }
    }
}