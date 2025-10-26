package racingcar.domain;

import org.junit.jupiter.api.Test;
import racingcar.strategy.MoveStrategy;
import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    @Test
    void 자동차_생성_테스트() {
        Car car = new Car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void move_전진조건_충족시_position_증가() {
        Car car = new Car("pobi");
        MoveStrategy strategy = new FixedMoveStrategy(4);

        car.move(strategy);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void move_전진조건_불충족시_position_유지() {
        Car car = new Car("pobi");
        MoveStrategy strategy = new FixedMoveStrategy(3);

        car.move(strategy);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void move_여러번_호출시_누적_증가() {
        Car car = new Car("pobi");
        MoveStrategy strategy = new FixedMoveStrategy(5);

        car.move(strategy);
        car.move(strategy);
        car.move(strategy);

        assertThat(car.getPosition()).isEqualTo(3);
    }

    @Test
    void getPositionDisplay_position만큼_하이픈_반환() {
        Car car = new Car("pobi");
        MoveStrategy strategy = new FixedMoveStrategy(7);

        car.move(strategy);
        car.move(strategy);

        assertThat(car.getPositionDisplay()).isEqualTo("--");
    }

    @Test
    void getPositionDisplay_position이_0일때_빈문자열_반환() {
        Car car = new Car("pobi");
        assertThat(car.getPositionDisplay()).isEqualTo("");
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
}

