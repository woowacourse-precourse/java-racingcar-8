package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.MoveStrategy;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("전진 조건(true)일 때 자동차가 1칸 전진한다")
    void carMoves_WhenStrategyReturnsTrue() {
        Car car = new Car("pobi");
        MoveStrategy alwaysMove = () -> true; // 테스트용 스텁(Stub)

        car.move(alwaysMove);

        assertThat(car.getCurrentStatusString()).isEqualTo("pobi : -");
    }

    @Test
    @DisplayName("정지 조건(false)일 때 자동차가 멈춘다")
    void carStops_WhenStrategyReturnsFalse() {
        Car car = new Car("pobi");
        MoveStrategy neverMove = () -> false; // 테스트용 스텁(Stub)

        car.move(neverMove);

        assertThat(car.getCurrentStatusString()).isEqualTo("pobi : ");
    }
}