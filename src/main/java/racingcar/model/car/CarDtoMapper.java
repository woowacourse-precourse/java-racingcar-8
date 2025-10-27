package racingcar.model.car;

import java.util.List;
import racingcar.dto.CarDto;

public class CarDtoMapper {
    public List<CarDto> map(Cars cars) {
        return cars.stream()
                .map(CarDto::from)
                .toList();
    }
}
