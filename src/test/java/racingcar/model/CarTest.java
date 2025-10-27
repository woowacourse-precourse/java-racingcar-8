package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import racingcar.model.dto.CarSnapshot;

class CarTest {

    @Test
    void 정상적으로_자동차를_생성한다() {
        CarName carName = new CarName("pobi");

        Car car = new Car(carName);

        CarSnapshot snapshot = car.getSnapshot();
        assertThat(snapshot.name()).isEqualTo("pobi");
        assertThat(snapshot.position()).isEqualTo(BigInteger.ZERO);
    }

    @Test
    void 자동차_이름이_null이면_예외가_발생한다() {
        CarName carName = null;

        assertThatThrownBy(() -> new Car(carName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 필수 입니다.");
    }

    @ParameterizedTest
    @CsvSource({"1", "2", "3"})
    void 자동차가_N번_이동하면_위치가_N이_된다(int moveCount) {
        CarName carName = new CarName("pobi");
        Car car = new Car(carName);

        for (int i = 0; i < moveCount; i++) {
            car.move();
        }

        CarSnapshot snapshot = car.getSnapshot();
        assertThat(snapshot.position()).isEqualTo(BigInteger.valueOf(moveCount));
    }

    @Test
    void 이동_전후_snapshot이_다른_위치를_반환한다() {
        CarName carName = new CarName("pobi");
        Car car = new Car(carName);

        CarSnapshot beforeMove = car.getSnapshot();
        car.move();
        CarSnapshot afterMove = car.getSnapshot();

        assertThat(beforeMove.position()).isEqualTo(BigInteger.ZERO);
        assertThat(afterMove.position()).isEqualTo(BigInteger.ONE);
    }
}
