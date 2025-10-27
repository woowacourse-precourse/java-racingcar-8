package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

@DisplayName("자동차 이름 목록 입력 테스트")
public class CarNameListInputTest {

    InputReader inputReader = new InputReader();

    @Test
    @DisplayName("자동차 이름 목록에 좌우 빈 값이 있으면 제거한다.")
    public void shouldTrimWhenCarNameListHasWhitespace() {
        command("   유저1,유저2   ");
        String carNames = inputReader.getCarNames();
        Assertions.assertThat(carNames).isEqualTo("유저1,유저2");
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
