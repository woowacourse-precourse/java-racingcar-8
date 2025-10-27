package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class RacingGameTest {
    @Test
    void 경주_게임_생성() {
        Car[] cars = {new Car("pobi"), new Car("woni")};
        RacingGame game = new RacingGame(cars, 5);

        assertThat(game.getCars()).hasSize(2);
        assertThat(game.getRoundCount()).isEqualTo(5);
    }

    @Test
    void 모든_자동차가_같은_위치면_모두_우승자() {
        Car[] cars = {new Car("pobi"), new Car("woni"), new Car("jun")};
        RacingGame game = new RacingGame(cars, 0);

        List<Car> winners = game.getWinners();

        assertThat(winners).hasSize(3);
        assertThat(winners).extracting("name")
                .containsExactlyInAnyOrder("pobi", "woni", "jun");
    }
}
