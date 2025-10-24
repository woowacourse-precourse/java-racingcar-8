package racingcar;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayInputStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest {

    @AfterEach
    void tearDown() {
        Console.close();
    }

    @Test
    void 자동차_이름_입력_정상() {
        String input = "pobi,woni,jun\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InputView inputView = new InputView();
        List<String> carNames = inputView.readCarNames();

        assertThat(carNames).hasSize(3);
        assertThat(carNames).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 자동차_이름_공백_제거() {
        String input = " pobi , woni , jun \n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InputView inputView = new InputView();
        List<String> carNames = inputView.readCarNames();

        assertThat(carNames).containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 빈_문자열_입력시_예외_발생() {
        String input = "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InputView inputView = new InputView();

        assertThatThrownBy(() -> inputView.readCarNames())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력");
    }

    @Test
    void 시도_횟수_입력_정상() {
        String input = "5\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InputView inputView = new InputView();
        int racingCount = inputView.readRacingCount();

        assertThat(racingCount).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", " "})
    void 숫자가_아닌_시도_횟수_입력시_예외_발생(String input) {
        System.setIn(new ByteArrayInputStream((input + "\n").getBytes()));

        InputView inputView = new InputView();

        assertThatThrownBy(() -> inputView.readRacingCount())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    void 시도_횟수가_0일_때_예외_발생() {
        String input = "0\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InputView inputView = new InputView();

        assertThatThrownBy(() -> inputView.readRacingCount())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

    @Test
    void 시도_횟수가_음수일_때_예외_발생() {
        String input = "-1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        InputView inputView = new InputView();

        assertThatThrownBy(() -> inputView.readRacingCount())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }
}
