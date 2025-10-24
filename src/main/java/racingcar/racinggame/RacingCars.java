package racingcar.racinggame;

import java.util.List;
import racingcar.racinggame.predicate.MovePredicate;

public class RacingCars {

    private final List<RacingCar> racingCars;

    public RacingCars(List<RacingCar> racingCars) {
        this.racingCars = racingCars;
    }

    public void moveAll(MovePredicate movePredicate) {
        for (RacingCar racingCar : racingCars) {
            racingCar.move(movePredicate);
        }
    }

    public List<RacingCar> getRacingCars() {
        return racingCars;
    }

    public SnapShot toSnapShot() {
        List<RacingCar> cars = racingCars.stream().map(RacingCar::copy).toList();
        return new SnapShot(cars);
    }
}
