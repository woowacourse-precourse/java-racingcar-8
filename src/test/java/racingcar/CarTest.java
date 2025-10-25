package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.CarSnapshot;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("Car 생성 시 초기 위치(position)는 0이어야 한다")
    void createCar_initialPositionIsZero() {
        Car car = new Car("pobi");

        assertThat(car.getPosition()).isEqualTo(0);
        assertThat(car.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("move(true)를 호출하면 위치가 1 증가한다")
    void moveIfAllowed_true_increasePosition() {
        Car car = new Car("pobi");

        car.move(true);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("move(false)를 호출하면 위치는 증가하지 않는다")
    void moveIfAllowed_false_doesNotIncreasePosition() {
        Car car = new Car("pobi");

        car.move(false);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("여러 번의 move 호출 결과가 누적되어 position이 증가한다")
    void moveIfAllowed_accumulates() {
        Car car = new Car("pobi");

        car.move(true);
        car.move(true);
        car.move(false);
        car.move(true);

        assertThat(car.getPosition()).isEqualTo(3);
    }

    @Test
    @DisplayName("Car는 스냅샷으로 name과 position을 그대로 보존한 CarSnapshot을 만들 수 있다")
    void toSnapshot_keepsNameAndPosition() {
        Car car = new Car("pobi");

        car.move(true);
        car.move(true);

        CarSnapshot snapshot = car.toSnapshot();

        assertThat(snapshot.getName()).isEqualTo("pobi");
        assertThat(snapshot.getPosition()).isEqualTo(2);
    }

    @Test
    @DisplayName("위치는 음수가 될 수 없다 (어떤 이동에서도 position이 감소하지 않는다)")
    void position_isNeverNegative() {
        Car car = new Car("pobi");

        car.move(false);
        car.move(false);
        car.move(false);

        assertThat(car.getPosition()).isGreaterThanOrEqualTo(0);
    }
}
