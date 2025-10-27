package racingcar.util;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RandomMoveConditionTest {

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("랜덤 숫자가 4 이상이면 이동 가능")
    public void canMove_whenRandomNumberIsGreaterOrEqualToThreshold(int randomNumber) {
        // given
        RandomNumberGenerator randomNumberGenerator = mock(RandomNumberGenerator.class);
        given(randomNumberGenerator.generate()).willReturn(randomNumber);
        RandomMoveCondition moveCondition = new RandomMoveCondition(randomNumberGenerator);

        // when
        boolean result = moveCondition.canMove();

        // then
        assertThat(result).isTrue();
    }


    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("랜덤 숫자가 4 미만이면 이동 불가능")
    public void canMove_whenRandomNumberIsLessThanThreshold(int randomNumber) {
        // given
        RandomNumberGenerator randomNumberGenerator = mock(RandomNumberGenerator.class);
        given(randomNumberGenerator.generate()).willReturn(randomNumber);
        RandomMoveCondition moveCondition = new RandomMoveCondition(randomNumberGenerator);

        // when
        boolean result = moveCondition.canMove();

        // then
        assertThat(result).isFalse();
    }
}
