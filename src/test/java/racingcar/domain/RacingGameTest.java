package racingcar.domain;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class RacingGameTest {

    @Test
    void 게임을_시작하면_자동차가_이동하거나_멈춘다() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        RacingGame game = new RacingGame(cars, 3);

        game.playRound();

        assertThat(cars.get(0).getPosition()).isGreaterThanOrEqualTo(0);
        assertThat(cars.get(1).getPosition()).isGreaterThanOrEqualTo(0);
    }

    @Test
    void 가장_먼저_간_자동차가_우승자이다() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");

        pobi.move(4);  // 전진
        woni.move(3);  // 멈춤

        RacingGame game = new RacingGame(List.of(pobi, woni), 1);
        assertThat(game.getWinners()).containsExactly("pobi");
    }
}
