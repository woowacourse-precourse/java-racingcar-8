package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void 전략_true면_한칸_전진() {
        Car car = Car.of("a");
        car.moveIf(() -> true);
        assertThat(car.position()).isEqualTo(1);
    }

    @Test
    void 전략_false면_정지() {
        Car car = Car.of("a");
        car.moveIf(() -> false);
        assertThat(car.position()).isZero();
    }

    @Test
    void 스냅샷_형식() {
        Car car = Car.of("a");
        car.moveIf(() -> true);
        car.moveIf(() -> true);
        assertThat(car.snapshot()).isEqualTo("a : --");
    }
}