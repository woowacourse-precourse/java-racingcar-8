package racingcar.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("[SUCCESS] 랜덤 숫자가 4 이상인 경우 자동차의 위치는 +1 되어야 한다.")
    public void car_go_four_or_more() {
        // given
        Car car = new Car("pobi");
        Integer beforeCar = car.getNow();
        Integer randomNum = 4;

        // when
        car.goOrStop(randomNum);
        Integer afterCar = car.getNow();

        // then
        Assertions.assertThat(afterCar).isEqualTo(beforeCar + 1);
    }

    @Test
    @DisplayName("[SUCCESS] 랜덤 숫자가 4 미안인 경우 자동차의 위치는 유지되어야 한다.")
    public void car_stop_less_than_four() {
        Car car = new Car("pobi");
        Integer beforeCar = car.getNow();
        Integer randomNum = 3;

        // when
        car.goOrStop(randomNum);
        Integer afterCar = car.getNow();

        // then
        Assertions.assertThat(afterCar).isEqualTo(beforeCar);
    }
}