package racingcar.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {
    Validator validator = new Validator();

    @Test
    void 비어있는_자동차_이름_예외처리_테스트1() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                validator.validateCarName(List.of("", "지눅", "지눌"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 비어있는_자동차_이름_예외처리_테스트2() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                validator.validateCarName(List.of(" ", "지눅", "지눌"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 자동차_이름_5자_초과_예외처리_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                validator.validateCarName(List.of("가나다라마바", "지눅", "지눌"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 자동차_이름_중복_예외처리_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                validator.validateCarName(List.of("지눅", "지눅", "지눌"));
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 시도할_횟수로_양의정수를_입력하지_않은_경우_예외처리_테스트1() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                validator.validateTrialCount(-1L);
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 시도할_횟수로_양의정수를_입력하지_않은_경우_예외처리_테스트2() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                validator.validateTrialCount(0L);
            }).isInstanceOf(IllegalArgumentException.class);
        });
    }
}
