package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest {

    @Test
    @DisplayName("Cars from 생성메서드에 사이즈가 5가 넘는 Car 이름 배열이 주어지면 IllegalArgumentException이 발생한다")
    void fromTest() {
        String[] carNames = {"pobi", "woni", "wowow", "qqqq6", "rain", "sun"};

        assertSimpleTest(() ->
                assertThatThrownBy(() -> Cars.from(carNames))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

}