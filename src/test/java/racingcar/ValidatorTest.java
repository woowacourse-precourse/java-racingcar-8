package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class ValidatorTest {

    private Validator validator;
    @BeforeEach
    void setUp() {
        validator = new Validator();
    }


    // tryCountvalidate() 테스트
    @Test
    @DisplayName("시도 횟수 검증 (성공): 양의 정수는 통과")
    void tryCount_Success() {
        String validTryCount1 = "1";
        String validTryCount2 = "123";

        assertDoesNotThrow(() -> validator.tryCountvalidate(validTryCount1));
        assertDoesNotThrow(() -> validator.tryCountvalidate(validTryCount2));
    }

    @Test
    @DisplayName("시도 횟수 검증 (실패): 0은 예외 발생")
    void tryCount_Fail_Zero() {
        String invalidTryCount = "0";

        assertThatThrownBy(() -> validator.tryCountvalidate(invalidTryCount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수 검증 (실패): 문자는 예외 발생")
    void tryCount_Fail_String() {
        String invalidTryCount = "abc";

        assertThatThrownBy(() -> validator.tryCountvalidate(invalidTryCount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수 검증 (실패): 음수는 예외 발생")
    void tryCount_Fail_Negative() {
        String invalidTryCount = "-1";

        assertThatThrownBy(() -> validator.tryCountvalidate(invalidTryCount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // nameLengthvalidate() 테스트

    @Test
    @DisplayName("이름 길이 검증 (성공): 5자 이하는 통과")
    void nameLength_Success() {
        List<String> validNames = Arrays.asList("pobi", "woni", "12345", "");

        assertDoesNotThrow(() -> validator.nameLengthvalidate(validNames));
    }

    @Test
    @DisplayName("이름 길이 검증 (실패): 6자 이상 예외 발생")
    void nameLength_Fail_TooLong() {
        List<String> invalidNames = Arrays.asList("pobi", "woni", "porsche");

        assertThatThrownBy(() -> validator.nameLengthvalidate(invalidNames))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름 길이 검증 (실패): 6자 하나만 있어도 예외 발생")
    void nameLength_Fail_SingleTooLong() {
        List<String> invalidNames = Arrays.asList("123456");

        assertThatThrownBy(() -> validator.nameLengthvalidate(invalidNames))
                .isInstanceOf(IllegalArgumentException.class);
    }
}