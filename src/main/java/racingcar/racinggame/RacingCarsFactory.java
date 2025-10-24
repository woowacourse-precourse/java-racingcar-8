package racingcar.racinggame;

import java.util.List;

public class RacingCarsFactory {

    public static RacingCars create(List<String> names) {
        return new RacingCars(toRacingCars(names));
    }

    private static List<RacingCar> toRacingCars(List<String> names) {
        return names.stream().map(RacingCar::new).toList();
    }
}
