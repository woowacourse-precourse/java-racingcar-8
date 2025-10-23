package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class RaceGameTest {

    @Nested
    @DisplayName("경기 생성 테스트")
    class CreateRaceGame {

        @DisplayName("사용자 입력 값으로 경기 객체를 생성한다.")
        @Test
        void shouldCreateRaceGame_whenValidInput() {
            // given
            List<String> carNames = List.of("carA", "carB", "carC", "carD");
            int rounds = 5;

            // when
            RaceGame raceGame = RaceGame.create(carNames, rounds);

            // then
            assertThat(raceGame).isNotNull();
            assertThat(raceGame.getCars()).hasSize(4);
        }

        @DisplayName("중복된 자동차 이름이 있으면 예외가 발생한다.")
        @Test
        void shouldThrowException_whenDuplicateNames() {
            // given
            List<String> carNames = List.of("carA", "carA", "carB", "carC");

            // when & then
            assertThatThrownBy(() -> RaceGame.create(carNames, 5))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("중복");
        }

        @Nested
        @DisplayName("한 경기 실행 테스트")
        class PlayRound {

            @DisplayName("한 경기를 실행하면 자동차들이 이동했는지 확인한다.")
            @Test
            void shouldMoveCarsAfterPlay() {
                // given
                List<String> carNames = List.of("carA", "carB", "carC", "carD");
                int rounds = 5;
                RaceGame raceGame = RaceGame.create(carNames, rounds);

                // when
                List<Car> cars = raceGame.playRound();
                System.out.println(cars.stream().map(Car::getDistance).toList());

                // then
                boolean anyCarMoved = cars.stream()
                        .anyMatch(car -> car.getDistance() > 0);
                assertThat(anyCarMoved).isTrue();
            }
        }


        @Nested
        @DisplayName("우승자 찾기 테스트")
        class FindWinners {

            @DisplayName("경기 실행 후 가장 멀리 간 자동차를 우승자로 반환한다.")
            @Test
            void shouldReturnCarsWithMaxDistanceAsWinners() {
                // given
                List<String> carNames = List.of("carA", "carB", "carC", "carD");
                int rounds = 5;
                RaceGame raceGame = RaceGame.create(carNames, rounds);
                for (int i = 0; i < rounds; i++) {
                    raceGame.playRound();
                }

                // when
                List<Car> winners = raceGame.findWinners();

                // then
                int maxDistance = raceGame.getCars().stream()
                        .mapToInt(Car::getDistance)
                        .max()
                        .orElse(0);

                assertThat(winners).isNotEmpty();
                assertThat(winners).allMatch(car -> car.getDistance() == maxDistance);
            }

        }


    }
}