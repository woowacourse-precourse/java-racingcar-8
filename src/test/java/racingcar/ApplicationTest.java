package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.MoveRule;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    private final MoveRule moveRule = new MoveRule();
    @Test
    void 자동차_전진_테스트() {
        Car car = new Car("pobi");
        car.forward(moveRule.canMove(MOVING_FORWARD));
        assertThat(car.getDistance()).isOne();
    }

    @Test
    void 자동차_정지_테스트() {
        Car car = new Car("pobi");
        car.forward(moveRule.canMove(STOP));
        assertThat(car.getDistance()).isZero();
    }

    @Test
    void 자동차_전진_누적_테스트() {
        Car car = new Car("woni");
        int[] tryCounts = {MOVING_FORWARD, STOP, STOP, MOVING_FORWARD, STOP};

        for (int t : tryCounts) {
            car.forward(moveRule.canMove(t));
        }

        assertThat(car.getDistance()).isEqualTo(2);

    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
