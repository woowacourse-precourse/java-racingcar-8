package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class CarTest {

    @Test
    void 무작위_값이_4_이상일_경우_이동() {
        Car car = new Car("막스");

        Assertions.assertRandomNumberInRangeTest(
                () -> {
                    car.tryMove();
                    car.tryMove();
                },
                4, 9
        );

        assertThat(car.getCarStatus().position()).isEqualTo(2);
    }

    @Test
    void 무작위_값이_3_이하일_경우_이동하지_않음() {
        Car car = new Car("막스");

        Assertions.assertRandomNumberInRangeTest(
                () -> {
                    car.tryMove();
                    car.tryMove();
                },
                3, 2
        );

        assertThat(car.getCarStatus().position()).isEqualTo(0);
    }

    @Test
    void 무작위_값이_3_이하일_경우_이동() {
        Car car = new Car("막스");

        Assertions.assertRandomNumberInRangeTest(
                car::tryMove,
                3
        );

        assertThat(car.getCarStatus().position()).isEqualTo(0);
    }

    @Test
    void 자동차_이름으로_Car_생성() {
        String carName = "막스";

        Car car = new Car(carName);

        assertThat(car.getCarStatus().name()).isEqualTo(carName);
    }

    @Test
    void 이름이_5자를_초과하면_에러_발생() {
        String inputText = "막스베르스타펜";

        assertThatThrownBy(() -> new Car(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "\t", " ", "  ", "\n", "\r", "\f"})
    void 이름이_비어있으면_에러_발생(String inputText) {
        assertThatThrownBy(() -> new Car(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
