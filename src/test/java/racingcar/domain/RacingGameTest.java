package racingcar.domain;

import org.junit.jupiter.api.Test;
import racingcar.strategy.MoveStrategy;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public class RacingGameTest {
    @Test
    void 게임_생성_테스트() {
        List<String> carNames = List.of("pobi", "crong", "honux");
        MoveStrategy strategy = new FixedMoveStrategy(5);

        RacingGame game = new RacingGame(carNames, 5, strategy);

        assertThat(game).isNotNull();
        assertThat(game.getCars()).hasSize(3);
    }

    @Test
    void 단일_우승자_테스트() {
        List<String> carNames = List.of("pobi", "crong");
        MoveStrategy strategy = new SequentialMoveStrategy(5, 3);

        RacingGame game = new RacingGame(carNames, 1, strategy);

        assertThat(game.getCars().get(0).getPosition()).isEqualTo(0);
    }

    @Test
    void 여러_라운드_진행_테스트() {
        List<String> carNames = List.of("pobi", "crong");
        MoveStrategy strategy = new FixedMoveStrategy(5);

        RacingGame game = new RacingGame(carNames, 3, strategy);

        assertThat(game.getCars()).hasSize(2);
    }

    @Test
    void getCars_자동차_목록_반환() {
        List<String> carNames = List.of("pobi", "crong", "honux");
        MoveStrategy strategy = new FixedMoveStrategy(5);

        RacingGame game = new RacingGame(carNames, 1, strategy);
        List<Car> cars = game.getCars();

        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("crong");
        assertThat(cars.get(2).getName()).isEqualTo("honux");
    }

    private static class FixedMoveStrategy implements MoveStrategy {
        private final int value;

        public FixedMoveStrategy(int value) {
            this.value = value;
        }

        @Override
        public int generateRandomNumber() {
            return value;
        }
    }

    private static class SequentialMoveStrategy implements MoveStrategy {
        private final int[] values;
        private int index = 0;

        public SequentialMoveStrategy(int... values) {
            this.values = values;
        }

        @Override
        public int generateRandomNumber() {
            int value = values[index % values.length];
            index++;
            return value;
        }
    }
}

