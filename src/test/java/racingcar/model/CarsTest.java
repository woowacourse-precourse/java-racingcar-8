package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.model.exception.CarNamesDuplicatedException;
import racingcar.model.exception.CarNamesEmptyException;
import racingcar.model.vo.CarName;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest {
    @Test
    @DisplayName(",로 구분된 자동차 이름들을 입력하면 Cars에 등록된다")
    void carsFromTest() {
        // given
        List<String> rawCarNames = List.of("a", "b", "c");
        // when
        Cars cars = Cars.from(rawCarNames);
        // then
        assertThat(cars.count()).isEqualTo(rawCarNames.size());
        assertThat(cars.asList())
                .extracting(Car::carName)
                .containsExactlyInAnyOrder(CarName.of("a"), CarName.of("b"), CarName.of("c"));
    }

    @Test
    @DisplayName("자동차들의 이름이 중복이라면 CarNamesDuplicatedException을 던진다")
    void carNamesDuplicatedTest() {
        // given
        List<String> rawCarNames = List.of("a", "b", "a");
        // when // then
        assertThatThrownBy(() -> Cars.from(rawCarNames))
                .isInstanceOf(CarNamesDuplicatedException.class);
    }

    @Test
    @DisplayName("빈 리스트의 경우 CarNamesEmptyException을 던진다")
    void carNamesEmptyTest() {
        // given
        List<String> rawCarNames = Collections.emptyList();
        // when// then
        assertThatThrownBy(() -> Cars.from(rawCarNames))
                .isInstanceOf(CarNamesEmptyException.class);
    }

    @Nested
    @DisplayName("raceRound(moveStrategy)")
    class RaceRoundTest {
        @Test
        @DisplayName("자동차들이 모두 이동 가능한 상황이라면 위치가 1증가한다")
        void carsAlwaysMoveTest() {
            // given
            Cars cars = Cars.from(List.of("a", "b", "c"));
            MoveStrategy moveStrategy = () -> true;

            // when
            cars.raceRound(moveStrategy);

            // then
            assertThat(cars.asList())
                    .extracting(car -> car.position().value())
                    .containsExactlyInAnyOrder(1, 1, 1);
        }

        @Test
        @DisplayName("자동차들이 모두 이동 불가능한 상황이라면 위치가 고정이다")
        void carsNeverMoveTest() {
            // given
            Cars cars = Cars.from(List.of("a", "b", "c"));
            MoveStrategy moveStrategy = () -> false;
            // when
            cars.raceRound(moveStrategy);

            // then
            assertThat(cars.asList())
                    .extracting(car -> car.position().value())
                    .containsExactlyInAnyOrder(0, 0, 0);
        }
    }
}