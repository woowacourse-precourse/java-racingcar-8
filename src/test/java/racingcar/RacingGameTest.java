package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RacingGameTest {
    @Test
    void 자동차_경주_게임_생성() {
        // given
        Cars cars = createCars();
        Round round = Round.of(5);
        MovingRule movingRule = () -> true;

        // when
        RacingGame game = RacingGame.of(cars, round, movingRule);

        // then
        assertThat(game).isNotNull();
    }

    @Test
    void 게임_진행_가능_여부_확인() {
        // given
        Cars cars = createCars();
        Round round = Round.of(3);
        MovingRule movingRule = () -> true;
        RacingGame game = RacingGame.of(cars, round, movingRule);

        // when & then
        assertThat(game.playable()).isTrue();
    }

    @Test
    void 게임_라운드_진행() {
        // given
        Cars cars = createCars();
        Round round = Round.of(1);
        MovingRule movingRule = () -> true;
        RacingGame game = RacingGame.of(cars, round, movingRule);

        // when
        game.play();

        // then
        assertThat(game.playable()).isFalse();
    }

    private Cars createCars() {
        List<Car> carList = List.of(
                Car.of(new Name("pobi")),
                Car.of(new Name("woni")),
                Car.of(new Name("jun"))
        );
        return Cars.of(carList);
    }
}
