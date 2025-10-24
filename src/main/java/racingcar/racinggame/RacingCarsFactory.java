package racingcar.racinggame;

import java.util.List;

public class RacingCarsFactory {

    public static RacingCars create() {
        return new RacingCars(List.of());
    }
}
