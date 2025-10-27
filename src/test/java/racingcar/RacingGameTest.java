package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

public class RacingGameTest {

    @Test
    @DisplayName("게임을 생성할 수 있다")
    void create_game() {
        Cars cars = Cars.from(List.of("pobi", "woni", "java"));
        Attempts attempts = new Attempts(5);

        RacingGame game = new RacingGame(cars, attempts);

        Assertions.assertThat(game).isNotNull();
    }

    @Test
    @DisplayName("게임의 우승자를 조회할 수 있다")
    void getWinners() {
        Cars cars = Cars.from(List.of("pobi", "woni", "java"));
        Attempts attempts = new Attempts(5);
        RacingGame game = new RacingGame(cars, attempts);

        game.play(() -> true);

        List<String> winners = game.getWinners();
        Assertions.assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "java");
    }
}
