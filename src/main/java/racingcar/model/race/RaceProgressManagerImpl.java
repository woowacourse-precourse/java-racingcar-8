package racingcar.model.race;

import racingcar.model.car.Car;
import racingcar.model.car.Cars;

public class RaceProgressManagerImpl implements RaceProgressManager {
    private final ForwardDecider forwardDecider;

    public RaceProgressManagerImpl(
            ForwardDecider forwardDecider
    ) {
        this.forwardDecider = forwardDecider;
    }

    @Override
    public void progress(Cars cars) {
        for (Car car : cars) {
            tryForward(car);
        }
    }

    private void tryForward(Car car) {
        if (forwardDecider.shouldForward()) {
            car.forward();
        }
    }
}
