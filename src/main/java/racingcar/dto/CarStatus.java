package racingcar.dto;

import racingcar.model.Car;

public record CarStatus(String name, int position) {
    public static CarStatus from(final Car car) {
        return new CarStatus(car.carName().value(), car.position().value());
    }
}
