package racingcar.hexagon.application;

import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Name;

public interface CarFactory {
    Car product(Name name);
}
