package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.dto.RoundResult;
import racingcar.domain.strategy.AlwaysMoveStrategy;

class RacingGameTest {

    private static final int TOTAL_ROUNDS = 3;

    private RacingGame game;

    @BeforeEach
    void setUp() {
        List<Car> cars = List.of(
                new Car("A", new AlwaysMoveStrategy()),
                new Car("B", new AlwaysMoveStrategy())
        );
        RacingCars racingCars = new RacingCars(cars);
        Round round = new Round(TOTAL_ROUNDS);
        game = new RacingGame(racingCars, round);
    }

    @Test
    @DisplayName("모든 라운드를 진행하면 hasNextRound()는 false를 반환해야 한다")
    void shouldReturnFalseAfterAllRounds() {
        for (int i = 0; i < TOTAL_ROUNDS; i++) {
            assertThat(game.hasNextRound()).isTrue();
            game.playNextRound();
        }

        assertThat(game.hasNextRound()).isFalse();
    }

    @Test
    @DisplayName("모든 라운드 진행 후 playNextRound() 호출 시 예외 발생")
    void shouldThrowExceptionWhenPlayingAfterAllRounds() {
        for (int i = 0; i < TOTAL_ROUNDS; i++) {
            game.playNextRound();
        }

        assertThatThrownBy(game::playNextRound)
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    @DisplayName("각 라운드 진행 시 RacingCars 상태가 RoundResult에 올바르게 반영되어야 한다")
    void shouldReflectRacingCarsStateInRoundResult() {
        for (int i = 0; i < TOTAL_ROUNDS; i++) {
            RoundResult result = game.playNextRound();

            final int expectedDistance = i + 1;
            assertThat(result.carStatuses())
                    .isNotEmpty()
                    .allSatisfy(status ->
                            assertThat(status.distance())
                                    .isEqualTo(expectedDistance)
                    );
        }
    }
}
