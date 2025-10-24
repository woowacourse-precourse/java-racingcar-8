package racingcar.racinggame;

import java.util.List;

public class SnapShot {

    private final List<RacingCar> racingCars;

    public SnapShot(List<RacingCar> racingCars) {
        this.racingCars = racingCars;
    }

    public List<RacingCar> getRacingCars() {
        return racingCars;
    }
}
