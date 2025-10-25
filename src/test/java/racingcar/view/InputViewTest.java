package racingcar.view;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class InputViewTest {
    InputView inputView = new InputView();

    @Test
    void 쉼표로_구분된_자동차_이름_입력받기() {
        List<String> result = inputView.parseCarNames("pobi,woni");

        assertThat(result).containsExactly("pobi", "woni");
    }
}
