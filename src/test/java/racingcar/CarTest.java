package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    Car testCar = new Car("test");

    @DisplayName("자동차 이름을 입력받아 저장, 포지션 초기값은 0")
    @Test
    void 자동차_생성_테스트() {
        Car constructorTestCar = new Car("pobi");

        assertThat(constructorTestCar.name()).isEqualTo("pobi");
        assertThat(constructorTestCar.position()).isEqualTo(0);
    }

    @DisplayName("자동차는 무작위 수에 따라 전진여부가 결정된다.")
    @Test
    void 자동차_전진_테스트() {
        int positionBefore = testCar.position();
        testCar.move(MOVING_FORWARD);
        int positionAfter = testCar.position();

        assertThat(positionAfter - positionBefore).isEqualTo(1);
    }

    @Test
    void 자동차_정지_테스트() {
        int positionBefore = testCar.position();
        testCar.move(STOP);
        int positionAfter = testCar.position();

        assertThat(positionAfter - positionBefore).isEqualTo(0);
    }
}
