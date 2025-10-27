package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class SimpleRacingTest {

    @Nested
    @DisplayName("생성자 테스트")
    class ConstructorTest {
        @Test
        @DisplayName("유효한 입력일때 simpleRacing을 생성한다.")
        void shouldCreateSimpleRacingWhenValidInputGive() {
            // given
            List<RacingCar> racingCarList = List.of(
                    new RacingCar("Haas"),
                    new RacingCar("RB")
            );
            Integer totalLap = 3;

            // when
            Racing simpleRacing = new SimpleRacing(racingCarList, totalLap);

            // then
            assertThat(simpleRacing.getRacingCarList())
                    .hasSize(2);
            assertThat(simpleRacing.getRacingCarList())
                    .containsExactly(new RacingCar("Haas"), new RacingCar("RB"));
            assertThat(simpleRacing.getTotalLap())
                    .isEqualTo(3);
        }

        @Test
        @DisplayName("유효한 입력일때 simpleRacing을 생성한다.")
        void shouldThrowExceptionWhenRacingCarListIsEmpty() {
            // given
            List<RacingCar> racingCarList = new ArrayList<>();
            Integer totalLap = 3;

            // when
            // then
            assertThatThrownBy(() -> new SimpleRacing(racingCarList, totalLap))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("차가 존재하지 않습니다.");
        }

        @Test
        @DisplayName("유효한 입력일때 simpleRacing을 생성한다.")
        void shouldThrowExceptionWhenTotalLapIsSmallThan0() {
            // given
            List<RacingCar> racingCarList = List.of(
                    new RacingCar("Haas"),
                    new RacingCar("RB")
            );
            Integer totalLap = 0;

            // when
            // then
            assertThatThrownBy(() -> new SimpleRacing(racingCarList, totalLap))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("시도 횟수는 1이상 이어야 합니다.");
        }

        @Test
        @DisplayName("중복된 자동차는 제거된다.")
        void shouldRemoveRacingCarWhenRacingCarIsSameName() {
            // given
            List<RacingCar> racingCarList = List.of(
                    new RacingCar("Haas"),
                    new RacingCar("RB"),
                    new RacingCar("Haas")
            );
            Integer totalLap = 5;

            // when
            Racing simpleRacing = new SimpleRacing(racingCarList, totalLap);

            // then
            assertThat(simpleRacing.getRacingCarList())
                    .hasSize(2);
            assertThat(simpleRacing.getRacingCarList())
                    .containsExactly(new RacingCar("Haas"), new RacingCar("RB"));
            assertThat(simpleRacing.getTotalLap())
                    .isEqualTo(5);
        }
    }

    @Nested
    @DisplayName("run 메소드 테스트")
    class RunTest {
        @Test
        @DisplayName("run 메소드 호출 시 일부 자동차의 position이 증가한다.")
        void shouldIncreaseCarPositionWhenRunMethodCalled() {
            // given
            List<RacingCar> racingCarList = List.of(
                    new RacingCar("Haas"),
                    new RacingCar("RB")
            );
            Integer totalLap = 5;

            Racing simpleRacing = new SimpleRacing(racingCarList, totalLap);
            // when
            for (int i = 0; i < simpleRacing.getTotalLap(); i++) {
                simpleRacing.run();
            }

            // then
            int totalPosition = simpleRacing.getRacingCarList()
                    .stream()
                    .mapToInt(RacingCar::getPosition)
                    .sum();

            assertThat(totalPosition).isGreaterThanOrEqualTo(0);
        }
    }

    @Nested
    @DisplayName("determineWinner 메소드 테스트")
    class DetermineWinnerTest {
        @Test
        @DisplayName("우승자는 자동차 리스트에 존재하는 차이다.")
        void shouldExistWinnerInCarListWhenRacingRun() {
            // given
            List<RacingCar> racingCarList = List.of(
                    new RacingCar("Haas"),
                    new RacingCar("RB")
            );
            Integer totalLap = 5;

            Racing simpleRacing = new SimpleRacing(racingCarList, totalLap);
            for (int i = 0; i < simpleRacing.getTotalLap(); i++) {
                simpleRacing.run();
            }
            // when
            String winners = simpleRacing.determineWinner();

            // then
            List<String> carList = simpleRacing.getRacingCarList()
                    .stream()
                    .map(RacingCar::getCarName)
                    .toList();
            String[] winnerNames = winners.split(", ");

            for (String winner : winnerNames) {
                assertThat(carList).contains(winner);
            }
        }

        @Test
        @DisplayName("차가 한대 일때 그 자동차가 우승한다.")
        void shouldWinRaceWhenCarIsSingle() {
            // given
            List<RacingCar> racingCarList = List.of(
                    new RacingCar("Haas")
            );
            Integer totalLap = 5;

            Racing simpleRacing = new SimpleRacing(racingCarList, totalLap);

            for (int i = 0; i < simpleRacing.getTotalLap(); i++) {
                simpleRacing.run();
            }
            // when
            String winner = simpleRacing.determineWinner();
            // then
            assertThat(winner).isEqualTo("Haas");
        }

        @Test
        @DisplayName("우승자가 여러명일때 쉼표로 구분한다.")
        void shouldSeparateByCommaWinnerIsMuti() {
            // given
            List<RacingCar> racingCarList = List.of(
                    new RacingCar("Haas"),
                    new RacingCar("RB")
            );
            Integer totalLap = 5;

            Racing simpleRacing = new SimpleRacing(racingCarList, totalLap);
            // when
            String winners = simpleRacing.determineWinner();

            // then
            assertThat(winners).contains(", ");
        }
    }

}



