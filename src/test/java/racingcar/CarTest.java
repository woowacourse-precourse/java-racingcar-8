package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest {
    @DisplayName("자동차 이름을 입력받아 저장, 포지션 초기값은 0")
    @Test
    void 자동차_생성_테스트() {
        Car testCar = new Car("pobi");

        assertThat(testCar.name()).isEqualTo("pobi");
        assertThat(testCar.position()).isEqualTo(0);
    }
}
