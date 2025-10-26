package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class RacingGameTest {
    @Test
    @DisplayName("게임 라운드 진행 후 우승자 반환")
    void playGameAndGetWinners() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Cars cars = new Cars(List.of(car1, car2));

        RacingGame game = new RacingGame(cars, 3, List.of(
                List.of(4, 3),
                List.of(5, 2),
                List.of(3, 4)
        ));

        List<String> winners = game.play();
        assertThat(winners).containsExactly("pobi");
    }
}
