package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.exception.RacingcarException.*;

class InputViewTest {

    private final InputView inputView = new InputView();

    @AfterEach
    void tearDown() {
        Console.close();
    }

    @Test
    void 자동차_이름을_그대로_반환한다() {
        provideInput("pobi,woni");

        String names = inputView.readCarNames();

        assertThat(names).isEqualTo("pobi,woni");
    }

    @Test
    void 자동차_이름이_비어있으면_예외가_발생한다() {
        provideInput("");

        assertThatThrownBy(inputView::readCarNames)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(BLANK_INPUT.getMessage());
    }

    @Test
    void 시도_횟수를_숫자로_반환한다() {
        provideInput("3");

        int rounds = inputView.readRounds();

        assertThat(rounds).isEqualTo(3);
    }

    @Test
    void 시도_횟수가_숫자가_아니면_예외를_던진다() {
        provideInput("abc");

        assertThatThrownBy(inputView::readRounds)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NOT_INTEGER_INPUT.getMessage());
    }

    @Test
    void 시도_횟수가_소수이면_예외를_던진다() {
        provideInput("0.1");

        assertThatThrownBy(inputView::readRounds)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NOT_INTEGER_INPUT.getMessage());
    }

    @Test
    void 시도_횟수가_0이하이면_예외를_던진다() {
        provideInput("0");

        assertThatThrownBy(inputView::readRounds)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NOT_POSITIVE_NUMBER.getMessage());
    }

    @Test
    void 시도_횟수가_음수이면_예외를_던진다() {
        provideInput("-1");

        assertThatThrownBy(inputView::readRounds)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NOT_POSITIVE_NUMBER.getMessage());
    }

    private void provideInput(String input) {
        String value = input + System.lineSeparator();
        System.setIn(new ByteArrayInputStream(value.getBytes()));
    }
}
