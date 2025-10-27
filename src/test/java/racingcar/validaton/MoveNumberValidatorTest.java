package racingcar.validaton;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.validation.MoveNumberValidator;
import racingcar.validation.Validator;

public class MoveNumberValidatorTest {
    @ParameterizedTest
    @ValueSource(ints = {0, -4, -20})
    void 이동_횟수가_1이하면_예외(int testNum) {
        Validator<Integer> validator = new MoveNumberValidator();

        assertThatThrownBy(() -> validator.validate(testNum))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이동 횟수는 1회 이상이어야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 100})
    void 이동_횟수가_1이상이면_예외_없음(int testNum) {
        Validator<Integer> validator = new MoveNumberValidator();

        validator.validate(testNum);
    }
}