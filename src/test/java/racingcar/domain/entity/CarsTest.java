package racingcar.domain.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.vo.Name;
import racingcar.policy.MoveStrategy;

class CarsTest {

    @Test
    @DisplayName("moveAll(true) -> 모든 자동차가 1칸 전진")
    void moveAll_true() {
        // given
        List<Name> names = List.of(new Name("A"), new Name("B"), new Name("C"));
        Cars cars = Cars.from(names);

        MoveStrategy alwaysTrue = () -> true;

        // when
        cars.moveAll(alwaysTrue);

        // then
        assertThat(cars.getValues())
                .extracting(car -> car.getPosition().getValue())
                .containsExactly(1, 1, 1);
    }

    @Test
    @DisplayName("moveAll(false) -> 모두 정지")
    void moveAll_false() {
        // given
        List<Name> names = List.of(new Name("A"), new Name("B"), new Name("C"));
        Cars cars = Cars.from(names);

        MoveStrategy alwaysFalse = () -> false;

        // when
        cars.moveAll(alwaysFalse);

        // then
        assertThat(cars.getValues())
                .extracting(car -> car.getPosition().getValue())
                .containsExactly(0, 0, 0);
    }
}