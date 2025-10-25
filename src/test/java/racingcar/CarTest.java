package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class CarTest{

    @Test
    @DisplayName("자동차 이름 길이 제한테스트")
    void nameLengthTest() {
        assertThatThrownBy(() -> new Car("steven"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 5자 이하이어야 합니다.");
    }
}
