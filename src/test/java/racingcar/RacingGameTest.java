package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

class RacingGameTest {

    @Test
    void 기능_테스트() {
        RacingGame game = new RacingGame(Arrays.asList("pobi", "woni"));
        game.moveOnce();
        assertThat(game.getCars().size()).isEqualTo(2);
    }

    @Test
    void 예외_테스트() {
        assertThatThrownBy(() -> new RacingGame(Arrays.asList()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 우승자_테스트() {
        RacingGame game = new RacingGame(Arrays.asList("pobi", "woni"));
        game.getCars().get(0).move();
        int max = game.getCars().stream()
                .map(Car::getPosition)
                .max(Comparator.naturalOrder())
                .orElse(0);
        List<String> winners = game.getCars().stream()
                .filter(c -> c.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());
        assertThat(winners).containsExactly("pobi");
    }
}