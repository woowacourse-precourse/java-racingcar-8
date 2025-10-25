package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.Console;
import com.sun.security.jgss.GSSUtil;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

public class ViewTest {

    @Test
    void 자동차_이름_입력_테스트() {
        // Given
        String fakeInput = "pobi,woni";
        ByteArrayInputStream input = new ByteArrayInputStream(fakeInput.getBytes());
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(input);
        System.setOut(new PrintStream(output));
        Console.close();

        // When
        InputView inputView = new InputView();
        String result = inputView.inputCarNames();

        // Then
        String inputMessage = output.toString();
        assertThat(inputMessage).contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        assertThat(result).isEqualTo("pobi,woni");
    }

    @Test
    void 시도_횟수_입력_테스트() {
        // Given
        String fakeInput = "3";
        ByteArrayInputStream input = new ByteArrayInputStream(fakeInput.getBytes());
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(input);
        System.setOut(new PrintStream(output));

        // When
        InputView inputView = new InputView();
        int result = inputView.inputAttemptCount();

        // Then
        String inputMessage = output.toString();
        assertThat(inputMessage).contains("시도할 횟수는 몇 회인가요?");
        assertThat(result).isEqualTo(3);
    }

    @Test
    void 입력된_자동차_이름을_리스트로_변환() {
        // Given
        String fakeInput = "pobi,woni";
        //When
        InputParser inputParser = new InputParser();
        //Then
        List<String> carNames = inputParser.parserCarNames(fakeInput);
        assertThat(carNames).contains("woni");
        assertThat(carNames).contains("pobi");

        System.out.println(carNames.get(1));
    }

}
