package racingcar.model.car;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.dto.CarDto;

class CarDtoMapperTest {
    private final CarDtoMapper carDtoMapper = new CarDtoMapper();

    @Test
    void Cars로부터_CarDto_컬렉션을_생성한다() {
        // given
        List<String> carNames = List.of("carA", "carB");
        Cars cars = Cars.from(carNames);
        int expectedSize = carNames.size();

        // when
        List<CarDto> carDtoCollection = carDtoMapper.map(cars);

        // then
        Assertions.assertThat(carDtoCollection.size()).isEqualTo(expectedSize);
    }
}
