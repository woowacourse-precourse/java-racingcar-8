package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class ValidatorTest {
    Validator testValidator = new Validator();

    @DisplayName("5글자 이상의 자동차 이름 입력에 오류를 발생한다.")
    @Test
    void 자동차이름_글자수_테스트() {
        String name = "minjuu";

        assertThatThrownBy(() -> testValidator.validateName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("공백인 자동차 이름 입력에 오류를 발생한다.")
    @Test
    void 자동차이름_공백_테스트() {
        String name = "";

        assertThatThrownBy(() -> testValidator.validateName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차이름_스페이스_테스트() {
        String name = " ";

        assertThatThrownBy(() -> testValidator.validateName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차이름_탈출문자_테스트() {
        String name = "\\n";

        assertDoesNotThrow(
                () -> testValidator.validateName(name)
        );
    }

    @Test
    void 자동차이름_정규식표현_테스트() {
        String name = "[0-9]";

        assertDoesNotThrow(
                () -> testValidator.validateName(name)
        );
    }

    @DisplayName("공백인 자동차 이름 입력에 오류를 발생한다.")
    @Test
    void 중복된_자동차_이름_입력() {
        String[] names = new String[]{"pobi", "minju", "pobi"};

        assertThatThrownBy(() -> testValidator.validateNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @DisplayName("양의 정수가 아닌 라운드 횟수 입력은 오류를 발생한다.")
    @Test
    void 라운드횟수_음수입력() {
        String roundNumber = "-1";

        assertThatThrownBy(() -> testValidator.validateRoundNumber(roundNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 라운드횟수_문자입력() {
        String roundNumber = "둘";

        assertThatThrownBy(() -> testValidator.validateRoundNumber(roundNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 라운드횟수_공백입력() {
        String roundNumber = "";

        assertThatThrownBy(() -> testValidator.validateRoundNumber(roundNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 라운드횟수_스페이스_입력() {
        String roundNumber = " ";

        assertThatThrownBy(() -> testValidator.validateRoundNumber(roundNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 라운드횟수_int범위초과_입력() {
        String roundNumber = "2147483648";

        assertThatThrownBy(() -> testValidator.validateRoundNumber(roundNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
