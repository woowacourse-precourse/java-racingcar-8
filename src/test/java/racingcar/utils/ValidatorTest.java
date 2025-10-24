package racingcar.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Delimiter;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = new Validator(Delimiter.comma());
    }

    @Test
    @DisplayName("빈 입력값이 들어오면 예외가 발생한다 - 시도 횟수 검증")
    void validateTryCount_emptyInput_throwsException() {
        assertThatThrownBy(() -> validator.validateTryCount(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("공백은 입력이 불가 합니다.");
    }

    @Test
    @DisplayName("숫자가 아닌 입력값이 들어오면 예외가 발생한다")
    void validateTryCount_notNumber_throwsException() {
        assertThatThrownBy(() -> validator.validateTryCount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("해당 입력은 숫자 여야합니다.");
    }

    @Test
    @DisplayName("음수가 입력되면 예외가 발생한다")
    void validateTryCount_negativeNumber_throwsException() {
        assertThatThrownBy(() -> validator.validateTryCount("-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("해당 입력은 양수여야 합니다.");
    }

    @Test
    @DisplayName("양수 숫자가 입력되면 예외가 발생하지 않는다")
    void validateTryCount_positiveNumber_valid() {
        assertThatCode(() -> validator.validateTryCount("5"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("자동차 이름 입력이 공백이면 예외가 발생한다")
    void validateCarNames_emptyInput_throwsException() {
        assertThatThrownBy(() -> validator.validateCarNames("  "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("공백은 입력이 불가 합니다.");
    }

    @Test
    @DisplayName("자동차 이름 중 하나라도 공백이면 예외가 발생한다")
    void validateCarNames_containsEmptyName_throwsException() {
        assertThatThrownBy(() -> validator.validateCarNames("pobi,,crong"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("공백은 입력이 불가 합니다.");
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 예외가 발생한다")
    void validateCarNames_duplicateName_throwsException() {
        assertThatThrownBy(() -> validator.validateCarNames("pobi,crong,pobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("차 이름은 중복 될 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 이름이 너무 길면 예외가 발생한다")
    void validateCarNames_tooLongName_throwsException() {
        assertThatThrownBy(() -> validator.validateCarNames("pobizzz"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름이 너무 깁니다.");
    }

    @Test
    @DisplayName("자동차 이름이 정상적일 경우 예외가 발생하지 않는다")
    void validateCarNames_validNames_noException() {
        assertThatCode(() -> validator.validateCarNames("pobi,crong"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("자동차 목록이 비어있으면 예외가 발생한다")
    void validateEmptyCollections_emptyList_throwsException() {
        assertThatThrownBy(() -> validator.validateEmptyCollections(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("차 목록이 비어있습니다.");
    }

    @Test
    @DisplayName("자동차 목록이 null이면 예외가 발생한다")
    void validateEmptyCollections_nullList_throwsException() {
        assertThatThrownBy(() -> validator.validateEmptyCollections(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("차 목록이 비어있습니다.");
    }

    @Test
    @DisplayName("자동차 목록이 비어있지 않으면 예외가 발생하지 않는다")
    void validateEmptyCollections_nonEmptyList_noException() {
        List<Car> cars = List.of(Car.of("pobizz"));
        assertThatCode(() -> validator.validateEmptyCollections(cars))
                .doesNotThrowAnyException();
    }
}
