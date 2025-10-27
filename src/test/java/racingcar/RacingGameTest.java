package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.RacingGame;

public class RacingGameTest {

    @Test
    void 경주에_참여하는_차들을_관리한다() {
        Car jun = new Car("jun");
        Car pobi = new Car("pobi");

        RacingGame racingGame = new RacingGame(List.of(jun, pobi));
        assertThat(racingGame.getCars()).hasSize(2);
        assertThat(racingGame.getCars()).contains(jun, pobi);
    }
}
