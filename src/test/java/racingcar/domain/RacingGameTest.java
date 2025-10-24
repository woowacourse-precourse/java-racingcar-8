package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {


    @Test
    @DisplayName("모든 차가 이동 가능한 전략일 경우 playRound() 호출 시 모두 이동한다")
    void playRoundAllCarsMove() {
        List<Car> cars = List.of(Car.of("pobi"), Car.of("crong"));
        MoveStrategy alwaysMove = () -> true;
        RacingGame game = RacingGame.of(cars, alwaysMove);

        game.playRound();

        assertThat(cars)
                .extracting(Car::getDistance)
                .containsExactly(1, 1);
    }

    @Test
    @DisplayName("이동 불가능한 전략일 경우 playRound() 호출 시 아무 차도 이동하지 않는다")
    void playRoundNoCarsMove() {
        List<Car> cars = List.of(Car.of("pobi"), Car.of("crong"));
        MoveStrategy neverMove = () -> false;
        RacingGame game = RacingGame.of(cars, neverMove);

        game.playRound();

        assertThat(cars)
                .extracting(Car::getDistance)
                .containsExactly(0, 0);
    }

    @Test
    @DisplayName("가장 많이 이동한 자동차가 우승자로 선택된다")
    void findWinnersReturnsCarsWithMaxDistance() {
        Car pobi = Car.of("pobi");
        Car crong = Car.of("crong");
        Car honux = Car.of("honux");

        pobi.move();
        pobi.move();
        crong.move();
        honux.move();
        honux.move();

        RacingGame game = RacingGame.of(List.of(pobi, crong, honux), () -> true);

        List<Car> winners = game.findWinners(game.getCars());

        assertThat(winners)
                .extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "honux");
    }

    @Test
    @DisplayName("참가 자동차가 없을 경우 findWinners()는 빈 리스트를 반환한다")
    void findWinnersReturnsEmptyWhenNoCars() {
        RacingGame game = RacingGame.of(List.of(), () -> true);

        List<Car> winners = game.findWinners(List.of());

        assertThat(winners).isEmpty();
    }

    @Test
    @DisplayName("findWinners()는 최대 이동 거리와 동일한 거리의 자동차만 필터링한다")
    void findWinnersFiltersCarsByMaxDistance() {
        Car pobi = Car.of("pobi");
        Car crong = Car.of("crong");

        pobi.move(); // pobi: 1
        crong.move();
        crong.move(); // crong: 2

        RacingGame game = RacingGame.of(List.of(pobi, crong), () -> true);

        List<Car> winners = game.findWinners(game.getCars());

        assertThat(winners)
                .hasSize(1)
                .extracting(Car::getName)
                .containsExactly("crong");
    }
}
