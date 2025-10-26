package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import racingcar.model.Car;

class RacingViewTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("자동차 이름 입력 메시지가 올바르게 출력된다")
    void printCarNameInputMessage() {
        // when
        RacingView.printCarNameInputMessage();

        // then
        assertThat(outputStream.toString())
                .contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    @Test
    @DisplayName("시도 횟수 입력 메시지가 올바르게 출력된다")
    void printAttemptCountInputMessage() {
        // when
        RacingView.printAttemptCountInputMessage();

        // then
        assertThat(outputStream.toString()).contains("시도할 횟수는 몇 회인가요?");
    }

    @Test
    @DisplayName("실행 결과 메시지가 올바르게 출력된다")
    void printExecutionResultMessage() {
        // when
        RacingView.printExecutionResultMessage();

        // then
        assertThat(outputStream.toString()).contains("\n실행 결과");
    }

    @Test
    @DisplayName("라운드 결과가 올바르게 출력된다")
    void printRoundResult() {
        // given
        List<Car> cars = Arrays.asList(
                new Car("pobi"),
                new Car("woni"));

        // when
        RacingView.printRoundResult(cars);

        // then
        String output = outputStream.toString();
        assertThat(output).contains("pobi : ");
        assertThat(output).contains("woni : ");
    }

    @Test
    @DisplayName("우승자 목록이 올바르게 출력된다")
    void printWinners() {
        // given
        List<String> winners = Arrays.asList("pobi", "woni");

        // when
        RacingView.printWinners(winners);

        // then
        assertThat(outputStream.toString()).contains("최종 우승자 : pobi, woni");
    }

    @Test
    @DisplayName("에러 메시지가 올바르게 출력된다")
    void printErrorMessage() {
        // given
        String errorMessage = "에러가 발생했습니다.";

        // when
        RacingView.printErrorMessage(errorMessage);

        // then
        assertThat(outputStream.toString()).contains(errorMessage);
    }
}
