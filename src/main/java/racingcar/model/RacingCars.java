package racingcar.model;

import java.util.List;
import racingcar.model.predicate.MovePredicate;
import racingcar.model.predicate.MovePredicateFactory;

public record RacingCars(List<RacingCar> racingCars) {

    public void moveAll(MovePredicateFactory movePredicateFactory) {
        for (RacingCar racingCar : racingCars) {
            MovePredicate predicate = movePredicateFactory.createPredicate();
            racingCar.move(predicate);
        }
    }

    public SnapShot toSnapShot() {
        List<RacingCar> cars = racingCars.stream().map(RacingCar::copy).toList();
        return new SnapShot(cars);
    }

    public static RacingCars from(List<String> names) {
        return new RacingCars(toRacingCars(names));
    }

    private static List<RacingCar> toRacingCars(List<String> names) {
        return names.stream().map(RacingCar::new).toList();
    }
}
