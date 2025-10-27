package racingcar.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("[SUCCESS] 랜덤 숫자가 4 이상인 경우 자동차의 위치는 +1 되어야 한다.")
    public void car_go_four_or_more() {
        // given
        Car car = new Car("pobi", 3);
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
        Car car = new Car("pobi", 4);
        Integer beforeCar = car.getNow();
        Integer randomNum = 3;

        // when
        car.goOrStop(randomNum);
        Integer afterCar = car.getNow();

        // then
        Assertions.assertThat(afterCar).isEqualTo(beforeCar);
    }

    @Test
    @DisplayName("[SUCCESS] 현재 위치(now)가 비교 대상보다 작은 경우 음수를 반환해야 한다.")
    void compareNow_whenNowIsLessThanMaxMove_returnsNegative() {
        // given
        Car car = new Car("pobi", 2);
        Integer maxMove = 5;

        // when
        int result = car.compareNow(maxMove);

        // then
        Assertions.assertThat(result).isLessThan(0);
    }

    @Test
    @DisplayName("[SUCCESS] 현재 위치(now)와 비교 대상이 같은 경우 0을 반환해야 한다.")
    void compareNow_whenNowEqualsMaxMove_returnsZero() {
        // given
        Car car = new Car("pobi", 3);
        Integer maxMove = 3;

        // when
        int result = car.compareNow(maxMove);

        // then
        Assertions.assertThat(result).isZero();
    }

    @Test
    @DisplayName("[SUCCESS] 현재 위치(now)가 비교 대상보다 큰 경우 양수를 반환해야 한다.")
    void compareNow_whenNowIsGreaterThanMaxMove_returnsPositive() {
        // given
        Car car = new Car("pobi", 6);
        Integer maxMove = 4;

        // when
        int result = car.compareNow(maxMove);

        // then
        Assertions.assertThat(result).isGreaterThan(0);
    }
}