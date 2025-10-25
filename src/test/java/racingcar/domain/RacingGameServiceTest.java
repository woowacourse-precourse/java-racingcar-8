package racingcar.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.strategy.AlwaysMoveStrategy;
import racingcar.strategy.AlwaysStopStrategy;
import racingcar.strategy.MoveStrategy;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


class RacingGameServiceTest {
    private Car car1;
    private Car car2;
    private List<Car> cars;

    @BeforeEach
    void setUp(){
        car1 = Car.createCar("car1");
        car2 = Car.createCar("car2");
        cars = new ArrayList<>(List.of(car1,car2));
    }

    @Test
    @DisplayName("항상 전진하는 전략을 주입받으면 모든 차를 전진시킨다.")
    void playRound_with_move_strategy() {
        MoveStrategy moveStrategy = new AlwaysMoveStrategy();
        RacingGameService game = new RacingGameService(cars,moveStrategy);

        game.playRound();

        assertThat(car1.getPosition()).isEqualTo(1);
        assertThat(car2.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("항상 스톱하는 전략을 주입받으면 모든 차를 스톱시킨다.")
    void playRound_with_stop_strategy() {
        MoveStrategy moveStrategy = new AlwaysStopStrategy();
        RacingGameService game = new RacingGameService(cars,moveStrategy);

        game.playRound();

        assertThat(car1.getPosition()).isEqualTo(0);
        assertThat(car2.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("getWinners()는 단독 우승자를 정확히 반환한다.")
    void getWinners_return_single_winner() {
        car1.move();

        RacingGameService game = new RacingGameService(cars, new AlwaysStopStrategy());

        List<String> winners = game.getWinners();

        assertThat(winners).containsExactly("car1");
    }

    @Test
    @DisplayName("getWinners()는 공동 우승자들을 정확히 반환한다.")
    void getWinners_return_multiple_winners() {
        car1.move();
        car2.move();
        RacingGameService game = new RacingGameService(cars, new AlwaysStopStrategy());

        List<String> winners = game.getWinners();

        assertThat(winners).containsExactlyInAnyOrder("car1", "car2");
    }

}