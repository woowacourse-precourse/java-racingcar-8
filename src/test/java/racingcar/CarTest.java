package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class CarTest {
    @Test
    void 자동차이름_공백_구성_예외처리() {
        Assertions.assertThatThrownBy(() -> {
            new Car(" ");
        }).hasMessage("자동차 이름은 공백으로 이루어질 수 없습니다.");
    }
}
