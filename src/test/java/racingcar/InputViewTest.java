package racingcar;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.assertj.core.api.Assertions.assertThat;

class InputViewTest {
    @AfterEach
    void closeConsole() {
        Console.close();
    }

    @Test
    void 자동차_이름_입력() {
        System.setIn(new ByteArrayInputStream("pobi,woni,jun".getBytes()));
        InputView inputView = new InputView();
        assertThat(inputView.readCarNames()).isEqualTo("pobi,woni,jun");
    }

    @Test
    void 시도_횟수_입력() {
        System.setIn(new ByteArrayInputStream("5".getBytes()));
        InputView inputView = new InputView();
        assertThat(inputView.readRoundCount()).isEqualTo("5");
    }
}