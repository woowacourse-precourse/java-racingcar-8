package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class CarTest {

    @Test
    void 생성_시_이름과_진행도_초기화_확인() {
        String name = "pobi";

        Car car = new Car(name);

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getProgress()).isZero();
    }

    @Test
    void 차량_전진이_잘_반영() {
        Car car = new Car("jun");

        car.advanceStep();
        car.advanceStep();
        car.advanceStep();

        assertThat(car.getProgress()).isEqualTo(3);
    }

}
