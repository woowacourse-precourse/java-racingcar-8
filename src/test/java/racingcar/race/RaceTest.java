package racingcar.race;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RaceTest {

    @Test
    @DisplayName("정상적인 숫자 입력 시 객체가 생성된다")
    void validInputCreatesRaceObject() {
        Race race = new Race("3");
        assertThat(race).isNotNull();
    }

    @Test
    @DisplayName("숫자가 아닌 값 입력 시 예외 발생")
    void nonIntegerThrowsException() {
        assertThatThrownBy(() -> new Race("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("0 이하 입력 시 예외 발생")
    void lessThanOneThrowsException() {
        assertThatThrownBy(() -> new Race("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}