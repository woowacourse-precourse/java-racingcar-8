package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

public class CarTest extends NsTest {

    private final Car car = new Car("nahowo", 1, 2);

    @Test
    void 자동차_상태_출력() {
        car.printCarStatus();
        assertThat(output().contains("nahowo : --"));
    }

    @Override
    protected void runMain() {
    }
}
