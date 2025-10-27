package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static racingcar.message.ErrorMessage.TRY_COUNT_IS_NOT_POSITIVE_NUMBER;

@DisplayName("시도 횟수 입력 테스트")
public class TryCountInputTest {

    InputReader inputReader = new InputReader();

    @Test
    @DisplayName("시도 횟수는 양수이다.")
    public void shouldPassWhenTryCountIsPositive() {
        command("3");
        int tryCount = inputReader.getTryNumber();
        Assertions.assertThat(tryCount).isEqualTo(3);
    }

    @Test
    @DisplayName("시도 횟수는 음수일 수 없다.")
    public void shouldThrowExceptionWhenTryCountIsNegativeNumber() {
        command("-1");
        Assertions.assertThatThrownBy(() -> {
            inputReader.getTryNumber();
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage(TRY_COUNT_IS_NOT_POSITIVE_NUMBER.getMessage());
    }

    @Test
    @DisplayName("시도 횟수는 0 일 수 없다.")
    public void shouldThrowExceptionWhenTryCountIsZero() {
        command("0");
        Assertions.assertThatThrownBy(() -> {
                    inputReader.getTryNumber();
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage(TRY_COUNT_IS_NOT_POSITIVE_NUMBER.getMessage());
    }

    @Test
    @DisplayName("시도 횟수는 문자열일 수 없다.")
    public void shouldThrowExceptionWhenTryCountIsString() {
        command("ㄱ");
        Assertions.assertThatThrownBy(() -> {
                    inputReader.getTryNumber();
        }).isInstanceOf(IllegalArgumentException.class)
                .hasMessage(TRY_COUNT_IS_NOT_POSITIVE_NUMBER.getMessage());
    }

    private void command(final String... results) {
        byte[] bytes = String.join("\n", results).getBytes();
        System.setIn(new ByteArrayInputStream(bytes));
    }

    @AfterEach
    void tearDown() {
        Console.close();
        System.setIn(System.in);
    }

}
