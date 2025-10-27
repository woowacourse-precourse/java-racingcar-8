package racingcar.domain;

import org.junit.jupiter.api.Test;
import racingcar.strategy.AlwaysMove;
import racingcar.strategy.NeverMove;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class RacingGameTest {

    @Test
    void 라운드_진행과_공동우승() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        RacingGame game = new RacingGame(cars);

        game.playOneRound(List.of(new AlwaysMove(), new NeverMove(), new NeverMove())); // pobi:+1
        game.playOneRound(List.of(new AlwaysMove(), new NeverMove(), new AlwaysMove())); // pobi:+1, jun:+1

        Winners winners = game.findWinners();
        assertThat(winners.names()).containsExactlyInAnyOrder("pobi", "jun");
    }
}
