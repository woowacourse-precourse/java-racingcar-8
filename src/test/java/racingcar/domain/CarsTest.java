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

    @Test
    @DisplayName("[SUCCESS] 우승자는 1명 이상이어야 한다.")
    public void winner_is_more_than_one() {
        // given
        Cars cars = Cars.of(List.of("pobi", "woni", "jun"));

        // when
        cars.roundProcess();
        cars.roundProcess();
        cars.roundProcess();
        cars.roundProcess();

        // then
        Assertions.assertThat(cars.judgeWinner().split(",").length).isGreaterThan(0);
    }

}