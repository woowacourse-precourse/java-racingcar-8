package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ViewTest {
    String InputMessage = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    @Test
    void 자동차_이름_입력_테스트 () {
        // Given
        String fakeInput = "pobi,woni";
        ByteArrayInputStream input = new ByteArrayInputStream(fakeInput.getBytes());
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(input);
        System.setOut(new PrintStream(output));

        // When
        InputView inputView = new InputView();
        String result = inputView.inputCarNames();

        // Then
        String inputMessage = output.toString();
        assertThat(inputMessage).contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        assertThat(result).isEqualTo("pobi,woni");
    }
}
