package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.dto.CarStatus;
import racingcar.model.exception.CarNamesDuplicatedException;
import racingcar.model.exception.CarNamesEmptyException;
import racingcar.model.vo.CarName;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest {
    private static MoveStrategy sequence(boolean... moves) {
        return new MoveStrategy() {
            int index = 0;

            @Override
            public boolean movable() {
                if (index >= moves.length) return false;
                return moves[index++];
            }
        };
    }

    @Test
    @DisplayName(",로 구분된 자동차 이름들을 입력하면 Cars에 등록된다")
    void carsFromTest() {
        // given
        List<String> rawCarNames = List.of("a", "b", "c");
        // when
        Cars cars = Cars.from(rawCarNames);
        // then
        assertThat(cars.count()).isEqualTo(rawCarNames.size());
        assertThat(cars.snapshot())
                .extracting(CarStatus::name)
                .containsExactlyInAnyOrder("a", "b", "c");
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
            assertThat(cars.snapshot())
                    .extracting(CarStatus::position)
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
            assertThat(cars.snapshot())
                    .extracting(CarStatus::position)
                    .containsExactlyInAnyOrder(0, 0, 0);
        }
    }

    @Nested
    @DisplayName("findWinners()")
    class FindWinnersTest {
        @Test
        @DisplayName("단 한 명의 우승자가 있는 경우 해당 CarName만 반환한다.")
        void singleWinnerTest() {
            // given
            Cars cars = Cars.from(List.of("a", "b", "c"));
            // when
            cars.raceRound(sequence(true, false, false));

            // then
            List<CarName> winners = cars.findWinners();
            assertThat(winners).hasSize(1);
            assertThat(winners).containsExactlyInAnyOrder(CarName.of("a"));
        }

        @Test
        @DisplayName("동점 우승자가 있을 때 모두 반환한다")
        void manyWinnersTest() {
            // given
            Cars cars = Cars.from(List.of("a", "b", "c"));
            // when
            cars.raceRound(sequence(true, true, true));

            // then
            List<CarName> winners = cars.findWinners();
            assertThat(winners).hasSize(3);
            assertThat(winners).containsExactlyInAnyOrder(CarName.of("a"), CarName.of("b"), CarName.of("c"));
        }

        @Test
        @DisplayName("모두 움직이지 않았다면 전원이 우승자다")
        void allNotMoveTest() {
            // given
            Cars cars = Cars.from(List.of("a", "b", "c"));
            // when
            cars.raceRound(sequence(false, false, false));
            // then
            List<CarName> winners = cars.findWinners();
            assertThat(winners).hasSize(3);
            assertThat(winners).containsExactlyInAnyOrder(CarName.of("a"), CarName.of("b"), CarName.of("c"));
        }

    }
}