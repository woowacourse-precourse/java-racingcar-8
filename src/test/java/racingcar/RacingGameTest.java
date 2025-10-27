package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.strategy.FixedMovementStrategy;
import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("RacingGame")
class RacingGameTest {
    private static final String CAR_NAME_1 = "pobi";
    private static final String CAR_NAME_2 = "woni";
    private static final String CAR_NAME_3 = "jun";

    private FixedMovementStrategy alwaysMoveStrategy;
    private FixedMovementStrategy neverMoveStrategy;
    private List<String> carNames;

    @BeforeEach
    void setUp() {
        alwaysMoveStrategy = new FixedMovementStrategy(true);
        neverMoveStrategy = new FixedMovementStrategy(false);
        carNames = Arrays.asList(CAR_NAME_1, CAR_NAME_2, CAR_NAME_3);
    }

    @Nested
    @DisplayName("Constructor tests")
    class ConstructorTest {

        @Test
        @DisplayName("Creates racing game with given parameters")
        void constructor_shouldCreateRacingGame_withGivenParameters() {
            int totalRounds = 5;
            RacingGame game = new RacingGame(carNames, totalRounds, alwaysMoveStrategy);

            assertThat(game.getCurrentRound()).isEqualTo(0);
            assertThat(game.getCarNames()).containsExactlyElementsOf(carNames);
            assertThat(game.getCurrentPositions()).containsExactly(0, 0, 0);
            assertThat(game.isFinished()).isFalse();
        }
    }

    @Nested
    @DisplayName("race method tests")
    class RaceMethodTest {

        @Test
        @DisplayName("Advances current round and moves cars when not finished")
        void race_shouldAdvanceRound_andMoveCars_whenNotFinished() {
            int totalRounds = 3;
            RacingGame game = new RacingGame(carNames, totalRounds, alwaysMoveStrategy);

            game.race();

            assertThat(game.getCurrentRound()).isEqualTo(1);
            assertThat(game.getCurrentPositions()).containsExactly(1, 1, 1);
            assertThat(game.isFinished()).isFalse();
        }

        @Test
        @DisplayName("Does not advance when game is finished")
        void race_shouldNotAdvance_whenGameIsFinished() {
            int totalRounds = 1;
            RacingGame game = new RacingGame(carNames, totalRounds, alwaysMoveStrategy);

            game.race();
            game.race();

            assertThat(game.getCurrentRound()).isEqualTo(1);
            assertThat(game.getCurrentPositions()).containsExactly(1, 1, 1);
        }

        @Test
        @DisplayName("Moves cars based on strategy")
        void race_shouldMoveCars_basedOnStrategy() {
            int totalRounds = 2;
            RacingGame game = new RacingGame(carNames, totalRounds, neverMoveStrategy);

            game.race();

            assertThat(game.getCurrentRound()).isEqualTo(1);
            assertThat(game.getCurrentPositions()).containsExactly(0, 0, 0);
        }
    }

    @Nested
    @DisplayName("isFinished method tests")
    class IsFinishedMethodTest {

        @Test
        @DisplayName("Returns false when current round is less than total rounds")
        void isFinished_shouldReturnFalse_whenCurrentRoundIsLessThanTotalRounds() {
            int totalRounds = 3;
            RacingGame game = new RacingGame(carNames, totalRounds, alwaysMoveStrategy);

            game.race();

            assertThat(game.isFinished()).isFalse();
        }

        @Test
        @DisplayName("Returns true when current round equals total rounds")
        void isFinished_shouldReturnTrue_whenCurrentRoundEqualsTotalRounds() {
            int totalRounds = 2;
            RacingGame game = new RacingGame(carNames, totalRounds, alwaysMoveStrategy);

            game.race();
            game.race();

            assertThat(game.isFinished()).isTrue();
        }
    }

    @Nested
    @DisplayName("findWinners method tests")
    class FindWinnersMethodTest {

        @Test
        @DisplayName("Returns all cars as winners when none have moved")
        void findWinners_shouldReturnAllCars_whenNoneHaveMoved() {
            int totalRounds = 1;
            RacingGame game = new RacingGame(carNames, totalRounds, neverMoveStrategy);

            List<String> winners = game.findWinners();

            assertThat(winners).containsExactlyInAnyOrderElementsOf(carNames);
        }

        @Test
        @DisplayName("Returns cars with maximum position")
        void findWinners_shouldReturnCarsWithMaximumPosition() {
            int totalRounds = 2;
            RacingGame game = new RacingGame(carNames, totalRounds, alwaysMoveStrategy);

            game.race();
            game.race();

            List<String> winners = game.findWinners();

            assertThat(winners).containsExactlyInAnyOrderElementsOf(carNames);
        }
    }

    @Nested
    @DisplayName("Multiple rounds tests")
    class MultipleRoundsTest {

        @Test
        @DisplayName("Handles multiple rounds correctly")
        void multipleRounds_shouldWorkCorrectly() {
            int totalRounds = 3;
            RacingGame game = new RacingGame(carNames, totalRounds, alwaysMoveStrategy);

            while (!game.isFinished()) {
                game.race();
            }

            assertThat(game.getCurrentRound()).isEqualTo(3);
            assertThat(game.getCurrentPositions()).containsExactly(3, 3, 3);
            assertThat(game.findWinners()).containsExactlyInAnyOrderElementsOf(carNames);
        }

        @Test
        @DisplayName("Tracks state through multiple rounds")
        void multipleRounds_shouldTrackStateCorrectly() {
            int totalRounds = 2;
            RacingGame game = new RacingGame(carNames, totalRounds, neverMoveStrategy);

            game.race();
            assertThat(game.getCurrentRound()).isEqualTo(1);
            assertThat(game.getCurrentPositions()).containsExactly(0, 0, 0);

            game.race();
            assertThat(game.getCurrentRound()).isEqualTo(2);
            assertThat(game.isFinished()).isTrue();
        }
    }
}