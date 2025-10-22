package racingcar.dto;

import racingcar.model.Car;

public record CarDto(
        String name,
        int forwardDistance
) {
    public static CarDto from(Car car) {
        return new CarDto(car.getName(), car.getForwardDistance());
    }
}
