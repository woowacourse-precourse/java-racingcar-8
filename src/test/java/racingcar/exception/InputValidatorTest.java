package racingcar.exception;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class InputValidatorTest {
    InputValidator inputValidator = new InputValidator();

    @Test
    void 자동차_이름에_공백이_포함되어_있을시_예외_처리() {
        String name = "car 1,car2";

        assertThatThrownBy(() -> {
            inputValidator.validateCarNames(name);
        }).isInstanceOf(IllegalArgumentException.class)
          .hasMessage("자동차 이름에 공백이 포함될 수 없습니다.");
    }

    @Test
    void 자동차_이름에_쉼표_이외의_다른_구분자_사용시_예외_처리() {
        String name = "car1;car2";

        assertThatThrownBy(() -> {
            inputValidator.validateCarNames(name);
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 쉼표(,)로 구분되어야 합니다. 다른 구분자를 사용하지 마세요.");
    }

    @Test
    void 자동차_이름이_비어있을경우_예외_처리() {
        List<String> carNames = List.of("car1", "");

        assertThatThrownBy(() -> {
            inputValidator.validateCarName(carNames);
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 빈 문자열일 수 없습니다.");
    }

    @Test
    void 자동차_이름이_5자를_초과할_경우_예외_처리() {
        List<String> carNames = List.of("car1abc", "car2");

        assertThatThrownBy(() -> {
            inputValidator.validateCarName(carNames);
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자를 초과할 수 없습니다.");
    }

    @Test
    void 자동차_이름이_중복될_경우_예외_처리() {
        List<String> carNames = List.of("car1", "car1", "car2");

        assertThatThrownBy(() -> {
            inputValidator.validateCarName(carNames);
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 중복될 수 없습니다.");
    }

    @Test
    void 시도_횟수가_숫자가_아니면_예외_처리() {
        String tryCount = "three";

        assertThatThrownBy(() -> {
            inputValidator.validateTryCount(tryCount);
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }
}