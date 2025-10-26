package racingcar.model;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarTest {
    @Test
    @DisplayName("자동차 이름 받기")
    void setName() {
        Car a = new Car("pobi");
        assertThat(a.getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("초과된 자동차 이름 예외 처리")
    void nameMoreThan5() {
        assertThatThrownBy(() -> new Car("pobiss"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름은 1~5자까지");
    }

    @Test
    @DisplayName("공백인 자동차 이름 예외 처리")
    void validName() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름은 1~5자까지");
    }

    @Test
    @DisplayName("4 이상 일때의 자동차 전진")
    void moveForward() {
        Car a = new Car("pobi");
        NumberGenerator fakeNumber = new FakeNumber(List.of(5));
        a.moveOrPause(fakeNumber);
        assertThat(a.getDistance()).isEqualTo(1);
    }

    @Test
    @DisplayName("4 미만 일때의 자동차 멈춤")
    void pause() {
        Car a = new Car("pobi");
        FakeNumber fakeNumber = new FakeNumber(List.of(3));
        a.moveOrPause(fakeNumber);
        assertThat(a.getDistance()).isEqualTo(0);
    }
}
