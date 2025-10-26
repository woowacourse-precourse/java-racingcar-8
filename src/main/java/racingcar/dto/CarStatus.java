package racingcar.dto;

import racingcar.model.Car;
import racingcar.model.Position;
import racingcar.model.vo.CarName;

public record CarStatus(CarName name, Position position) {
    public static CarStatus from(final Car car) {
        return new CarStatus(car.carName(), car.position());
    }
}
