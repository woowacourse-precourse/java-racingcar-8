package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    private static final MovePolicy AlwaysMovePolicy = car -> true;

    @Test
    @DisplayName("전진 조건을 만족하면 position이 1 증가한다")
    void move_when_policy_true() {
        Car car = new Car(new CarName("pobi"));

        car.run(AlwaysMovePolicy);

        CarStatus status = car.getCarStatus();
        assertThat(status.position()).isEqualTo(1);
        assertThat(status.name()).isEqualTo("pobi");
    }

    private static final MovePolicy NeverMovePolicy = car -> false;

    @Test
    @DisplayName("전진 조건이 거짓이면 position은 증가하지 않는다")
    void stay_when_policy_false() {
        Car car = new Car(new CarName("pobi"));

        car.run(NeverMovePolicy);

        assertThat(car.getCarStatus().position()).isEqualTo(0);
    }


}
