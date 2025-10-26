package racingcar.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

class CarsTest {
    @Test
    @DisplayName("[SUCCESS] 이름의 개수만큼 자동차가 생성되어야 한다.")
    public void random_number_always_in_range() {
        // given
        List<String> names = List.of("pobi", "woni", "jun", "young", "sun");

        // when
        Cars cars = Cars.of(names);

        // then
        Assertions.assertThat(cars.carsSize()).isEqualTo(names.size());
    }


}