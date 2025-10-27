package racingcar.domain.race;

import java.util.List;
import racingcar.domain.car.Car;
import racingcar.domain.support.NumberGenerator;

public class RaceRound {

    public void runOneRound(List<Car> cars, NumberGenerator generator) {
        for (Car car : cars) {
            int n = generator.nextInt0to9();
            car.move(n);
        }
    }
}
