package racingcar.domain.value;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CarNameTest {

    @Test
    @DisplayName("정상적인 자동차 이름을 생성한다")
    void createCarName() {
        // given
        String name = "pobi";

        // when
        CarName carName = new CarName(name);

        // then
        assertThat(carName.getValue()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("자동차 이름이 null일 경우 예외가 발생한다")
    void createCarNameWithNull() {
        // when & then
        assertThatThrownBy(() -> new CarName(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 null일 수 없습니다.");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"", " ", "  ", "\t", "\n"})
    @DisplayName("자동차 이름이 빈 문자열이거나 공백일 경우 예외가 발생한다")
    void createCarNameWithBlank(String name) {
        // when & then
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름");
    }

    @ParameterizedTest
    @ValueSource(strings = {"123456", "pobi123", "verylongname"})
    @DisplayName("자동차 이름이 5자를 초과할 경우 예외가 발생한다")
    void createCarNameWithExceedLength(String name) {
        // when & then
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자를 초과할 수 없습니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "ab", "abc", "abcd", "abcde"})
    @DisplayName("자동차 이름이 1자부터 5자까지 정상적으로 생성된다")
    void createCarNameWithValidLength(String name) {
        // when
        CarName carName = new CarName(name);

        // then
        assertThat(carName.getValue()).isEqualTo(name);
    }

    @Test
    @DisplayName("자동차 이름의 앞뒤 공백을 제거한다")
    void createCarNameWithTrim() {
        // given
        String name = "  pobi  ";

        // when
        CarName carName = new CarName(name);

        // then
        assertThat(carName.getValue()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("trim 후 빈 문자열이 되면 예외가 발생한다")
    void createCarNameWithTrimToBlank() {
        // given
        String name = "     ";

        // when & then
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어 있을 수 없습니다.");
    }
}