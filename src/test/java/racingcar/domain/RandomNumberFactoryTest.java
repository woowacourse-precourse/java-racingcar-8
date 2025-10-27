package racingcar.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RandomNumberFactoryTest {
    @Test
    @DisplayName("[SUCCESS] 랜덤 숫자가 항상 0이상 9이하의 값이어야 한다.")
    public void random_number_always_in_range() {
        // when
        Integer randomNumber = RandomNumberFactory.createRandomNumber();

        // then
        Assertions.assertThat(randomNumber).isBetween(0, 9);
    }
}