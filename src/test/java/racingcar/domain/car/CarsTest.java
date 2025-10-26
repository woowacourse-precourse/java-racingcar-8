package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.name.Name;
import racingcar.domain.name.Names;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {
    
    @Test
    @DisplayName("Cars 생성 성공 case")
    void createCarsFromNames() {
        Names names = new Names(Arrays.asList(
                new Name("pobi"),
                new Name("woni"),
                new Name("jun")
        ));

        Cars cars = Cars.from(names);

        assertThat(cars.getCars())
                .extracting(car -> car.getName().getValue())
                .containsExactly("pobi", "woni", "jun");
    }
}