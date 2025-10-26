package racingcar.domain.dto;

import racingcar.domain.Car;

public record CarStatus(String name, int distance) {

    public static CarStatus from(Car car) {
        return new CarStatus(car.getName(), car.getDistance());
    }
}
