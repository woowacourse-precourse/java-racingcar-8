package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest extends NsTest {

    @Test
    void 자동차_이름_입력_성공() {
        assertSimpleTest(() -> {
            run("pobi,woni,jun");
            InputView inputView = new InputView();
            List<String> names = inputView.readCarNames();
            assertThat(names).containsExactly("pobi", "woni", "jun");
        });
    }

    @Test
    void 자동차_이름_공백_제거() {
        assertSimpleTest(() -> {
            run("pobi , woni , jun");
            InputView inputView = new InputView();
            List<String> names = inputView.readCarNames();
            assertThat(names).containsExactly("pobi", "woni", "jun");
        });
    }

    @Test
    void 시도_횟수_입력_성공() {
        assertSimpleTest(() -> {
            run("5");
            InputView inputView = new InputView();
            int count = inputView.readRoundCount();
            assertThat(count).isEqualTo(5);
        });
    }

    @Test
    void 시도_횟수_0이하_입력시_예외_발생() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                run("0");
                InputView inputView = new InputView();
                inputView.readRoundCount();
            })
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("1 이상이어야 합니다");
        });
    }

    @Test
    void 시도_횟수_숫자가_아닐때_예외_발생() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> {
                run("abc");
                InputView inputView = new InputView();
                inputView.readRoundCount();
            })
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("숫자여야 합니다");
        });
    }

    @Override
    protected void runMain() {
        // Not used in this test
    }
}