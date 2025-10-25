package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.common.NumberGenerator;
import racingcar.domain.game.MoveRule;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    @Test
    @DisplayName("Car 객체 생성 테스트")
    void createCar() {
        // given
        String carName = "테스트카";

        // when
        Car car = Car.of(carName);

        // then
        assertThat(car.getName()).isEqualTo(carName);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("조건을 만족할 때 자동차가 이동해야 한다")
    void moveCar_WhenConditionIsMet() {
        // given
        Car car = Car.of("테스트카");
        NumberGenerator numberGenerator = () -> 4;
        MoveRule moveRule = MoveRule.ofDefault();

        // when
        car.tryMove(numberGenerator, moveRule);

        // then
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("조건을 만족하지 않을 때 자동차가 이동하지 않아야 한다")
    void notMoveCar_WhenConditionIsNotMet() {
        // given
        Car car = Car.of("테스트카");
        NumberGenerator numberGenerator = () -> 3;
        MoveRule moveRule = MoveRule.ofDefault();

        // when
        car.tryMove(numberGenerator, moveRule);

        // then
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("여러 번 이동 시도 후 위치가 정확히 반영되어야 한다")
    void multipleMovesReflectedInPosition() {
        // given
        Car car = Car.of("테스트카");
        NumberGenerator numberGenerator = new NumberGenerator() {
            private int count = 0;
            @Override
            public int pick() {
                count++;
                return count % 2 == 0 ? 3 : 5;
            }
        };
        MoveRule moveRule = MoveRule.ofDefault();

        // 첫 번째 시도: 이동 성공
        car.tryMove(numberGenerator, moveRule);

        // 두 번째 시도: 이동 실패
        car.tryMove(numberGenerator, moveRule);

        // 세 번째 시도: 이동 성공
        car.tryMove(numberGenerator, moveRule);

        // then
        assertThat(car.getPosition()).isEqualTo(2);
    }
}