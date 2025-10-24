package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


public class RandomNumberTest {
    @Test
    @DisplayName("랜덤한 숫자 뽑기")
    void pickRandom() {
        RandomNumber a = new RandomNumber();
        assertThat(a.pickRandom()).isBetween(0, 9);
    }

}
