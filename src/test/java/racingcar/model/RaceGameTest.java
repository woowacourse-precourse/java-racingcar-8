package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class RaceGameTest {

    static class SequenceRandom implements RaceGame.RandomNumberGenerator {
        private final int[] sequence;
        private int index = 0;

        public SequenceRandom(int... sequence) {
            this.sequence = sequence;
        }

        @Override
        public int generate() {
            int value = sequence[index % sequence.length];
            index++;
            return value;
        }
    }

    @Nested
    @DisplayName("경기 생성 테스트")
    class CreateRaceGame {

        @DisplayName("유효한 입력으로 RaceGame 객체를 생성한다")
        @Test
        void shouldCreateRaceGame_whenValidInput() {
            // given
            List<String> carNames = List.of("carA", "carB", "carC", "carD");
            int rounds = 5;
            RaceGame.RandomNumberGenerator sequenceRandom = new SequenceRandom(4, 4, 4, 4);

            // when
            RaceGame raceGame = new RaceGame(
                    carNames.stream().map(Car::create).toList(),
                    rounds,
                    sequenceRandom
            );

            // then
            assertThat(raceGame).isNotNull();
            assertThat(raceGame.getCars()).hasSize(4);
            assertThat(raceGame.getRoundCount()).isEqualTo(5);
        }
    }

    @Nested
    @DisplayName("한 경기 실행 테스트")
    class PlayRound {

        @DisplayName("경기를 한 번 실행하면 자동차들이 이동한다")
        @Test
        void shouldMoveCarsAfterPlay_whenRaceIsPlayedOnce() {
            // given
            List<String> carNames = List.of("carA", "carB", "carC", "carD");
            int rounds = 1;
            RaceGame.RandomNumberGenerator sequenceRandom = new SequenceRandom(4, 3, 2, 1);

            RaceGame raceGame = new RaceGame(
                    carNames.stream().map(Car::create).toList(),
                    rounds,
                    sequenceRandom
            );

            // when
            List<Car> cars = raceGame.playRound();

            // then
            assertThat(cars).anyMatch(car -> car.getDistance() > 0);
        }

        @DisplayName("경기를 실행해도 자동차의 개수는 변하지 않는다")
        @Test
        void shouldNotChangeCarCount_whenRaceIsPlayed() {
            // given
            List<String> carNames = List.of("carA", "carB", "carC");
            RaceGame.RandomNumberGenerator sequenceRandom = new SequenceRandom(4, 4, 4);

            RaceGame raceGame = new RaceGame(
                    carNames.stream().map(Car::create).toList(),
                    3,
                    sequenceRandom
            );

            // when
            List<Car> cars = raceGame.playRound();

            // then
            assertThat(cars).hasSize(3);
        }
    }

    @Nested
    @DisplayName("우승자 찾기 테스트")
    class FindWinners {

        @DisplayName("경기가 끝나면 가장 멀리 이동한 자동차를 우승자로 반환한다")
        @Test
        void shouldReturnCarsWithMaxDistance_whenRaceIsFinished() {
            // given
            List<String> carNames = List.of("carA", "carB", "carC", "carD");
            int rounds = 5;
            RaceGame.RandomNumberGenerator sequenceRandom = new SequenceRandom(4, 3, 2, 1, 4);
            RaceGame raceGame = new RaceGame(
                    carNames.stream().map(Car::create).toList(),
                    rounds,
                    sequenceRandom
            );

            // when
            for (int i = 0; i < rounds; i++) {
                raceGame.playRound();
            }
            List<Car> winners = raceGame.findWinners();

            // then
            int maxDistance = winners.stream().mapToInt(Car::getDistance).max().orElse(0);
            assertThat(winners).isNotEmpty();
            assertThat(winners).allMatch(car -> car.getDistance() == maxDistance);
        }

        @DisplayName("모든 자동차의 이동 거리가 같으면 모두 우승자로 반환한다")
        @Test
        void shouldReturnAllCars_whenAllHaveSameDistance() {
            // given
            List<String> carNames = List.of("carA", "carB", "carC");
            RaceGame.RandomNumberGenerator sequenceRandom = new SequenceRandom(4, 4, 4);
            RaceGame raceGame = new RaceGame(
                    carNames.stream().map(Car::create).toList(),
                    1,
                    sequenceRandom
            );

            // when
            List<Car> winners = raceGame.findWinners();

            // then
            assertThat(winners).hasSize(carNames.size());
        }
    }
}
