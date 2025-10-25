package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNameTest {

    @DisplayName("정상적인 자동차 이름을 생성한다")
    @ParameterizedTest
    @ValueSource(strings = {" ", "a", "ab\\\\\\", "abc  ", "a@c&e"})
    void should_CreateCarName_When_NameIsValid(String name) {
        // when
        CarName carName = new CarName(name);

        // then
        assertThat(carName.toString()).isEqualTo(name);
    }

    @DisplayName("자동차 이름이 null이면 예외가 발생한다")
    @Test
    void should_ThrowException_When_NameIsNull() {
        // given
        String name = null;

        // when & then
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("자동차 이름이 빈 문자열이면 예외가 발생한다")
    @Test
    void should_ThrowException_When_NameIsEmpty() {
        // given
        String name = "";

        // when & then
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"abcdef", "1234567", "가나다라마바"})
    void should_ThrowException_When_NameExceedsFiveCharacters(String name) {
        // when & then
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

