package racingcar.hexagon.application;

import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Driver;
import racingcar.hexagon.domain.Name;

public class RacingCarFactory implements CarFactory {
    private final DriverSupplier driverSupplier;

    public RacingCarFactory(DriverSupplier driverSupplier) {
        this.driverSupplier = driverSupplier;
    }

    @Override
    public Car product(Name name) {
        Driver Driver = driverSupplier.get();
        return Car.newOf(name, Driver);
    }
}
