package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class RacingGameTest {

    private RacingGame racingGame;

    @BeforeEach
    void setUp() {
        racingGame = new RacingGame(5);
    }

    @Nested
    class AddNewCarTest {

        @ParameterizedTest(name = "자동차 추가할 수 있는지 테스트")
        @ValueSource(strings = {"pobi", "tylors", "kim"})
        void addCarTest(String providedName) {
            Car car = new Car(providedName);

            racingGame.addParticipants(car);

            assertThat(racingGame.getRacingsCars()).contains(car);
        }

        @ParameterizedTest(name = "자동차 여러대를 동시에 추가할 수 있는지 테스트")
        @ValueSource(strings = {"pobi,tylor,kim", "alpha,beta,gamma"})
        void addCarWithMultipleNamesTest(String providedNames) {
            List<String> splitNames = Arrays.stream(providedNames.split(",")).toList();

            for (String name : splitNames) {
                Car car = new Car(name);
                racingGame.addParticipants(car);
            }

            assertThat(racingGame.getRacingsCars()).hasSize(3);
            assertThat(racingGame.getRacingsCars()).extracting(Car::getDriverName)
                .containsExactlyElementsOf(splitNames);
        }
    }

    @Nested
    class checkRoundRemainTest {

        @ParameterizedTest(name = "라운드가 남아 있을 때 isRoundRemain의 True 반환 테스트")
        @ValueSource(ints = {1, 2, 3})
        void isRoundRemainTest(int round) {
            racingGame = new RacingGame(round);

            assertThat(racingGame.isRoundRemain()).isTrue();
        }

        @ParameterizedTest(name = "라운드가 남아 있지 않을 때 isRoundRemain False 반환 테스트")
        @ValueSource(ints = {0})
        void isNotRoundRemainTest(int round) {
            racingGame = new RacingGame(round);

            assertThat(racingGame.isRoundRemain()).isFalse();

        }
    }

    @Nested
    class playRacingGameTest {

        @ParameterizedTest(name = "게임 실행 후 라운드 감소 테스트")
        @ValueSource(ints = {5, 2, 3})
        void checkRoundIsDecreaseAfterPlay(int roundNumber) {
            racingGame = new RacingGame(roundNumber);

            racingGame.play();

            assertThat(racingGame.isRoundRemain()).isTrue();
        }

        @ParameterizedTest(name = "게임 실행 후 라운드 소진 테스트")
        @ValueSource(ints = {1})
        void checkRoundIsZeroAfterPlay(int roundNumber) {
            racingGame = new RacingGame(roundNumber);

            racingGame.play();

            assertThat(racingGame.isRoundRemain()).isFalse();
        }

        @ParameterizedTest(name = " 충분한 게임 실행 후 차들의 위치 움직임 테스트")
        @CsvSource({
            "100, 'pobi,john,anna'",
            "200, 'a b,d'",
            "500, 'alpha'"
        })
        void checkDistanceAfterPlay(int roundNumber, String names) {
            racingGame = new RacingGame(roundNumber);
            List<String> splitNames = Arrays.stream(names.split(",")).toList();

            for (String name : splitNames) {
                racingGame.addParticipants(new Car(name));
            }

            while (racingGame.isRoundRemain()) {
                racingGame.play();
            }

            assertThat(racingGame.getRacingsCars())
                .anyMatch(car -> car.getCurrentDistance() > 4);
        }
    }

}