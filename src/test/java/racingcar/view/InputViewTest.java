package racingcar.view;

import org.junit.jupiter.api.Test;
import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.Application;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest extends NsTest {

    @Test
    void 정상_입력_테스트() {
        assertSimpleTest(() -> {
            run("pobi, woni", "2");
            assertThat(output())
                    .contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)")
                    .contains("시도할 횟수는 몇 회인가요?");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", ",,,,,"})
    void 자동차_이름_실패_테스트(String input) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(input, "3"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("자동차 이름을 잘못 입력하셨습니다.")
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {" "})
    void 이동횟수_공백_예외(String count) {
        InputView inputView = new InputView();
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", count))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("이동 횟수를 잘못 입력하셨습니다."));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "!", "3a"})
    void 이동횟수_문자입력_예외(String count) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", count))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("이동 횟수는 숫자만 입력해주세요."));
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "0"})
    void 이동횟수_음수또는0_예외(String count) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", count))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("이동 횟수는 1 이상이어야 합니다."));
    }

    @Override
    public void runMain() {
        Application.main(new String[]{}); // main 실행
    }
}