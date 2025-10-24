package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

class CarTest {

    @Test
    @DisplayName("전진 테스트")
    void tryToMoveTest() {
        // given
        MoveStrategy mustMove = () -> true;
        Car car = new Car(mustMove, "pobi");

        // when
        car.tryToMove();

        // then
        assertThat(car.toString()).isEqualTo("pobi : -");
    }
}