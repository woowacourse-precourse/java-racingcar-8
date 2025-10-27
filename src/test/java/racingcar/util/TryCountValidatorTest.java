package racingcar.util;

import static org.assertj.core.api.Assertions.assertThatCode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.enums.ExceptionMessages;

public class TryCountValidatorTest {
    private static final String TRY_COUNT_NOT_NATURAL_NUMBER = ExceptionMessages.TRY_COUNT_NOT_NATURAL_NUMBER.getMessage();
    private static final String TRY_COUNT_TOO_LARGE = ExceptionMessages.TRY_COUNT_TOO_LARGE.getMessage();

    private TryCountValidator tryCountValidator;

    @BeforeEach
    void setUp() {
        this.tryCountValidator = new TryCountValidator();
    }

    /**
     * 정상 테스트 케이스
     */
    @Test
    void 정상_시도_횟수() {
        //given
        String input = "5";

        //when & then
        assertThatCode(() -> tryCountValidator.validate(input))
                .doesNotThrowAnyException();

    }

    /**
     * 예외 테스트 케이스
     */
    @Test
    void 시도_횟수_빈_문자열() {
        //given
        String input = "";

        //when & then
        assertThatCode(() -> tryCountValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(TRY_COUNT_NOT_NATURAL_NUMBER);
    }

    @Test
    void 시도_횟수_문자_포함() {
        //given
        String input = "5a";

        //when & then
        assertThatCode(() -> tryCountValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(TRY_COUNT_NOT_NATURAL_NUMBER);
    }

    @Test
    void 시도_횟수_소수점_포함() {
        //given
        String input = "3.5";

        //when & then
        assertThatCode(() -> tryCountValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(TRY_COUNT_NOT_NATURAL_NUMBER);
    }

    @Test
    void 시도_횟수_1미만() {
        //given
        String input = "0";

        //when & then
        assertThatCode(() -> tryCountValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(TRY_COUNT_NOT_NATURAL_NUMBER);
    }

    @Test
    void 시도_횟수_오버플로우() {
        //given
        String input = "99999999999999999999999999";

        //when & then
        assertThatCode(() -> tryCountValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(TRY_COUNT_TOO_LARGE);
    }
}
