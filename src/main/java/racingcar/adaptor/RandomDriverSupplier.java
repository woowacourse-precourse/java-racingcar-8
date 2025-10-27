package racingcar.adaptor;

import racingcar.hexagon.application.DriverSupplier;
import racingcar.hexagon.domain.Driver;

public class RandomDriverSupplier implements DriverSupplier {

    @Override
    public Driver get() {
        return new RandomDriver();
    }
}
