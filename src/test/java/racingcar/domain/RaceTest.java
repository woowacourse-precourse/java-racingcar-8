package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RaceTest {

    @Test
    @DisplayName("시도할 횟수가 1 미만일 경우 예외를 발생시킨다.")
    void createRace_With_Invalid_Rounds_Should_Throw_Exception() {
        // given
        int invalidRounds = 0;

        // when & then
        assertThatThrownBy(() -> new Race(Collections.emptyList(), invalidRounds))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
