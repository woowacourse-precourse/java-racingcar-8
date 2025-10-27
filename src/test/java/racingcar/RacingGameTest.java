package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {
    @Test
    void 게임_생성() {
        RacingGame game = new RacingGame("pobi,woni,jun");
        List<Car> cars = game.getCars();
        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("woni");
        assertThat(cars.get(2).getName()).isEqualTo("jun");
    }

    @Test
    void 라운드_실행() {
        RacingGame game = new RacingGame("pobi");
        game.playRound();
        Car car = game.getCars().get(0);
        assertThat(car.getPosition()).isGreaterThanOrEqualTo(0);
    }

    @Test
    void 여러_라운드_실행() {
        RacingGame game = new RacingGame("pobi,woni");
        for (int i = 0; i < 5; i++) {
            game.playRound();
        }
        List<Car> cars = game.getCars();
        assertThat(cars.get(0).getPosition()).isGreaterThanOrEqualTo(0);
        assertThat(cars.get(1).getPosition()).isGreaterThanOrEqualTo(0);
    }
}