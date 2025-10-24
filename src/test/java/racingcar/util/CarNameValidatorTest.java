package racingcar.util;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.enums.ExceptionMessages;

public class CarNameValidatorTest {
    private static final String INVALID_CAR_NAME_LENGTH = ExceptionMessages.INVALID_CAR_NAME_LENGTH.getMessage();
    private static final String DUPLICATE_CAR_NAME = ExceptionMessages.DUPLICATE_CAR_NAME.getMessage();

    private CarNameValidator carNameValidator;

    @BeforeEach
    void setUp() {
        this.carNameValidator = new CarNameValidator();
    }

    /**
     * 정상 테스트 케이스
     */
    @Test
    void 단일_이름(){
        //given
        List<String> input = List.of("pobi");

        //when & then
        assertThatCode(() -> carNameValidator.verifyCarNames(input))
                .doesNotThrowAnyException();
    }

    @Test
    void 복수_이름() {
        //given
        List<String> input = List.of("pobi", "jun", "woni");

        //when & then
        assertThatCode(() -> carNameValidator.verifyCarNames(input))
                .doesNotThrowAnyException();
    }

    /**
     * 예외 테스트 케이스
     */
    @Test
    void 이름_길이_초과() {
        //given
        List<String> input = List.of("pobi", "junghun");

        //when & then
        assertThatThrownBy(() -> carNameValidator.verifyCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_CAR_NAME_LENGTH);
    }

    @Test
    void 빈_이름(){
        //given
        List<String> input = List.of("pobi", "");

        //when & then
        assertThatThrownBy(() -> carNameValidator.verifyCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_CAR_NAME_LENGTH);
    }

    @Test
    void 이름_중복() {
        //given
        List<String> input = List.of("pobi", "jun", "pobi");

        //when & then
        assertThatThrownBy(() -> carNameValidator.verifyCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(DUPLICATE_CAR_NAME);
    }

}
