package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CarStatus;

class CarTest {

    static final class AlwaysMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return true;
        }
    }

    static final class NeverMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return false;
        }
    }

    @Test
    @DisplayName("전진 조건을 만족하면 position이 1 증가한다")
    void move_when_policy_true() {
        Car car = new Car(new CarName("pobi"));

        car.run(new AlwaysMoves());

        CarStatus status = car.getCarStatus();
        assertThat(status.position()).isEqualTo(1);
        assertThat(status.name()).isEqualTo("pobi");
    }


    @Test
    @DisplayName("전진 조건이 거짓이면 position은 증가하지 않는다")
    void stay_when_policy_false() {
        Car car = new Car(new CarName("pobi"));

        car.run(new NeverMoves());

        assertThat(car.getCarStatus().position()).isEqualTo(0);
    }
}
