package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

public class CarTest extends NsTest {

    private final Car car = new Car("nahowo", 1, 2);
    private final static Integer MOVE = 4;
    private final static Integer STAY = 3;

    @Test
    void 자동차_상태_출력() {
        car.printCarStatus();
        assertThat(output().contains("nahowo : --"));
    }

    @Test
    void 자동차_이동_성공() {
        assertRandomNumberInRangeTest(
            () -> {
                car.move();
            },
            MOVE
        );
        assertThat(car.getMovedDistance() == 3);
    }

    @Test
    void 자동차_이동_실페() {
        assertRandomNumberInRangeTest(
            () -> {
                car.move();
            },
            STAY
        );
        assertThat(car.getMovedDistance() == 2);
    }

    @Override
    protected void runMain() {
    }
}
