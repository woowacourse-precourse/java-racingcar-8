package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

public class CarTest {
    @Test
    void 자동차이름_공백_구성_예외처리() {
        Assertions.assertThatThrownBy(() -> {
            new Car(" ");
        }).hasMessage("자동차 이름은 공백으로 이루어질 수 없습니다.");
    }

    @Test
    void 자동차이름_5자_초과_예외처리() {
        Assertions.assertThatThrownBy(() -> {
            new Car("abcdef");
        }).hasMessage("자동차 이름은 최대 5자까지 가능합니다.");
    }

    @Test
    void 무작위_값이_4이상이면_1칸_전진() {
        int roll = 4;

        Car car = new Car("pobi");
        car.moveByRoll(roll);
        Assertions.assertThat(car.getLocation())
                .isEqualTo(1);
    }

    @Test
    void 무작위_값이_4미만이면_정지() {
        int roll = 3;

        Car car = new Car("pobi");
        car.moveByRoll(roll);
        Assertions.assertThat(car.getLocation())
                .isEqualTo(0);
    }
}
