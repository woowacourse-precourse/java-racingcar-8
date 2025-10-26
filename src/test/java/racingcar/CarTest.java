package racingcar;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest {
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
        testCar.move(5);
        int positionAfter = testCar.position();

        assertThat(positionAfter - positionBefore).isEqualTo(1);
    }

    @Test
    void 자동차_정지_테스트() {
        int positionBefore = testCar.position();
        testCar.move(1);
        int positionAfter = testCar.position();

        assertThat(positionAfter - positionBefore).isEqualTo(0);
    }
}
