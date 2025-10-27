package racingcar.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class GameTest {
    @Test
    void 자동차_이름이_5이하인_경우_에러가_발생_안_하는_지() {
        // given
        Game game = new Game();
        List<String> carNames = List.of("a", "bb", "ccc");

        // when & then
        assertThatCode(() -> game.makeCars(carNames))
                .doesNotThrowAnyException();
    }

    @Test
    void 자동차_이름이_5이상인_경우_에러가_발생하는_지() {
        // given
        Game game = new Game();
        List<String> carNames = List.of("abcdef");

        // when & then
        assertThatThrownBy(() -> game.makeCars(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 자동차 이름은 5자 이하만 가능합니다.");
    }

    @Test
    void 우승자가_한_명일때_우승자를_잘_찾는_지() {
        // given
        Game game = new Game();
        Car car1 = new Car("a");
        Car car2 = new Car("b");
        Car car3 = new Car("c");

        car1.moveForward();
        car2.moveForward();
        car2.moveForward();
        car3.moveForward();

        List<Car> cars = List.of(car1, car2, car3);

        // when
        List<String> winnerNames = game.findWinners(cars);

        // then
        assertThat(winnerNames).containsExactly("b");
    }

    @Test
    void 우승자가_다수일때_우승자를_잘_찾는_지() {
        // given
        Game game = new Game();
        Car car1 = new Car("a");
        Car car2 = new Car("b");
        Car car3 = new Car("c");

        car1.moveForward();
        car2.moveForward();
        car2.moveForward();
        car3.moveForward();
        car3.moveForward();

        List<Car> cars = List.of(car1, car2, car3);

        // when
        List<String> winnerNames = game.findWinners(cars);

        // then
        assertThat(winnerNames).containsExactly("b", "c");
    }
}
