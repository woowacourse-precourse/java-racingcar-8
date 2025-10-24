package racingcar.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RaceCountValidatorTest {

    @DisplayName("1 이상의 값인 경우 예외가 발생하지 않는다")
    @Test
    void should_throwException_when_numberBiggerThan1() {
        // given
        int raceCount = 1;

        // when & then
        RaceCountValidator.validate(raceCount);
    }

    @DisplayName("1 미만의 값인 경우 예외가 발생한다")
    @Test
    void should_throwException_when_numberSmallerThan1() {
        // given
        int zero = 0;
        int negativeInt = -1;

        // when & then
        assertThatThrownBy(() -> RaceCountValidator.validate(zero))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");

        assertThatThrownBy(() -> RaceCountValidator.validate(negativeInt))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

}