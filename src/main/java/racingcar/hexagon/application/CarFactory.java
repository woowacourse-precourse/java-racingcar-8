package racingcar.hexagon.application;

import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;

public interface CarFactory {
    Car product(Name name);

    default Cars product(Names names) {
        Cars cars = new Cars();

        for (Name name : names) {
            Car car = product(name);
            cars = cars.add(car);
        }

        return cars;
    }
}
