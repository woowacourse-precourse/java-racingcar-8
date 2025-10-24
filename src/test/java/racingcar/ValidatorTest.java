package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {
    @Test
    void 자동차_이름_입력_대수_제한() {
        var carNames = List.of("pobi");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("경주할 자동차를 2대 이상 입력해주세요.(최대 10대)");
    }

    @Test
    void 빈_문자열_이름_사용_제한() {
        var carNames = List.of("pobi", "");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("빈 입력 또는 공백으로 된 이름은 사용할 수 없습니다.");
    }

    @Test
    void 자동차_이름이_5자_초과하면_예외_발생() {
        var carNames = List.of("pobi", "tjdakf");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하로만 지정할 수 있습니다.");
    }

    @Test
    void 영문자_숫자_완성형_한글_이외_입력_시_예외_발생() {
        var carNames = List.of("ㄴJinㄱ", "Lee#3");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름에는 영문자, 완성형 한글, 숫자만 사용 가능합니다.");
    }

    @Test
    void 중복된_이름_입력_시_예외() {
        var carNames = List.of("pobi", "cary", "pobi");

        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 중복되게 입력할 수 없습니다.");
    }

    @Test
    void 올바른_입력_테스트() {
        var carNames = List.of("pobi", "woni", "cary1", "cary2");

        assertThatNoException()
                .isThrownBy(() -> Validator.validateCarNames(carNames));
    }

    @Test
    void 시도할_횟수는_1부터_10사이의_자연수만_허용() {
        String[] input = {"11", "", "0", "삼", " 09"};
        for (String attemptCount : input) {
            assertThatThrownBy(() -> Validator.validateAttemptCount(attemptCount))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("시도할 횟수는 10 이하의 자연수만 입력 가능합니다.");
        }
    }
}