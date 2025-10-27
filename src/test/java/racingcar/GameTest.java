package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GameTest {

    @Test
    @DisplayName("최대 distance 검증 테스트")
    void findMaxDistance() {
        // given
        Game game = new Game();
        List<Car> cars = List.of(
                new Car("abcd", 3),
                new Car("abc", 4),
                new Car("cde", 5)
        );

        // when
        int maxDistance = game.maxDistance(cars);

        // then
        assertThat(maxDistance).isEqualTo(5);
    }

    @Test
    @DisplayName("우승자 검증 테스트")
    void findWinners() {
        // given
        Game game = new Game();
        List<Car> cars = List.of(
                new Car("abcd", 3),
                new Car("abc", 4),
                new Car("cde", 5),
                new Car("efg", 5)
        );
        int maxDistance = 5;

        // when
        List<Car> winners = game.winnerSelection(cars, maxDistance);

        // then
        Assertions.assertThat(winners)
                .hasSize(2)
                .extracting(Car::getName)
                .containsExactly("cde", "efg");
    }
}