package racingcar.racinggame;

import java.util.List;
import racingcar.racinggame.predicate.MovePredicate;
import racingcar.racinggame.predicate.MovePredicateFactory;

public class RacingCars {

    private final List<RacingCar> racingCars;

    public RacingCars(List<RacingCar> racingCars) {
        this.racingCars = racingCars;
    }

    public void moveAll(MovePredicateFactory movePredicateFactory) {
        for (RacingCar racingCar : racingCars) {
            MovePredicate predicate = movePredicateFactory.createPredicate();
            racingCar.move(predicate);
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
