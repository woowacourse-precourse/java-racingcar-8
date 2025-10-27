package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NameTest {

    @Test
    @DisplayName("이름이 5자를 초과할 경우 IllegalArgumentException이 발생해야 한다.")
    void createName_With_Name_Longer_Than_5() {
        String inputName = "javaji"; // 6자리 이름 검증
        assertThatThrownBy(() -> new Name(inputName)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 5자 이하일 경우 성공적으로 생성되어야 한다.")
    void createName_With_Valid_Name() {
        String inputName = "pobi"; // 4자리 이름
        assertThatCode(() -> new Name(inputName)).doesNotThrowAnyException();
    }
}

