package domain;

import static camp.nextstep.edu.missionutils.test.Assertions.*;
import static org.assertj.core.api.Assertions.*;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

class CarDisplayTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 자동차_상태_출력_테스트() {
        assertSimpleTest(() -> {
            Car car = new Car("ruler", 3);

            CarDisplay.display(car);

            assertThat(output()).contains("ruler : ---");
        });
    }

    @Override
    protected void runMain() {
    }
}