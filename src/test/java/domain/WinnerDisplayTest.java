package domain;

import static camp.nextstep.edu.missionutils.test.Assertions.*;
import static org.assertj.core.api.Assertions.*;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

class WinnerDisplayTest extends NsTest {
    @Test
    void 우승자_출력_테스트() {
        assertSimpleTest(() -> {
            Car[] cars = new Car[3];
            cars[0] = new Car("ruler", 1);
            cars[1] = new Car("chovy", 3);
            cars[2] = new Car("kiin", 3);

            WinnerDisplay.displayWinner(cars);

            assertThat(output()).contains("최종 우승자 : chovy, kiin");
        });
    }

    @Override
    protected void runMain() {

    }
}