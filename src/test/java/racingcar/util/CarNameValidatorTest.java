package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

class CarNameValidatorTest {

    @Test
    @DisplayName("유효한 자동차 이름 입력 시 자동차 리스트가 정상 생성된다.")
    void 자동차_이름_정상입력() {
        assertSimpleTest(() -> {
            List<Car> cars = CarFactory.createCars("pobi,woni,jun");

            assertThat(cars).hasSize(3);
            assertThat(cars).extracting(Car::getName)
                    .containsExactly("pobi", "woni", "jun");
        });
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 IllegalArgumentException이 발생한다.")
    void 자동차_이름_5자_초과시_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> CarFactory.createCars("pobi,abcdef"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("5자 이하");
        });
    }

    @Test
    @DisplayName("자동차 이름에 공백이 포함되어 있으면 IllegalArgumentException이 발생한다.")
    void 자동차_이름_공백_포함시_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> CarFactory.createCars("po bi,woni"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("공백");
        });
    }

    @Test
    @DisplayName("자동차 이름 사이에 빈 문자열이 존재하면 IllegalArgumentException이 발생한다.")
    void 자동차_이름_빈값_포함시_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> CarFactory.createCars("pobi,,woni"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("비어");
        });
    }

    @Test
    @DisplayName("자동차 이름 전체 입력이 비어 있을 경우 IllegalArgumentException이 발생한다.")
    void 자동차_이름_전체입력없음_예외() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> CarFactory.createCars(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("비어");
        });
    }
}
