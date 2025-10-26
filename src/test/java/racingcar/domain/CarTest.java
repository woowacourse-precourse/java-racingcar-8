package racingcar.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static racingcar.config.AppConfig.car;

class CarTest {

    @Test
    public void 생성() {
        Car car = car("pobi");
        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    public void run() {
        Engine fixedEngine = new FixedEngine(3);
        Car car = new Car("pobi", fixedEngine);
        car.run();
        assertThat(car.getPosition()).isEqualTo(3);
    }

    // 테스트 전용 엔진
    static class FixedEngine implements Engine {
        private final int fixedValue;

        FixedEngine(int fixedValue) {
            this.fixedValue = fixedValue;
        }

        @Override
        public int run() {
            return fixedValue;
        }
    }
}