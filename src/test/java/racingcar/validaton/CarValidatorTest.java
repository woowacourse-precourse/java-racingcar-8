package racingcar.validaton;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.validation.CarValidator;
import racingcar.validation.Validator;

public class CarValidatorTest {
    private static Validator<String> validator = new CarValidator();

    @ParameterizedTest
    @ValueSource(strings = {"a      b", "abcdef", "diqpvnakld", ".;.;.;.;.;."})
    void 이름_5자리_초과시_예외(String testName) {
        assertThatThrownBy(() -> validator.validate(testName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이름은 5자리 이하로 입력해주세요.");
    }
}