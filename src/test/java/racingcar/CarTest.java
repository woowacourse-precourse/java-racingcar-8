package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 자동차_이름이_비어있으면_예외발생() {
        assertThatThrownBy(() -> Car.getInstance(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름이_6자이상이면_에외발생(){
        assertThatThrownBy(() -> Car.getInstance("mozmin"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 랜덤숫자가_4이상일때_전진(){

        Car car = Car.getInstance("momo");

        MoveWay moveWay = new MoveWay();

        car.move(moveWay);

        assertThat(car.getPosition()).isEqualTo(1);
    }

}
