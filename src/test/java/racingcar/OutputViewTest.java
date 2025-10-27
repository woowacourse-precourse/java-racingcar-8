package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static racingcar.OutputView.printGameResult;
import static racingcar.OutputView.printWinners;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutputViewTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("실행 결과 출력 테스트")
    void printResult() {
        // given
        List<Car> cars = List.of(
                new Car("abc", 2),
                new Car("cde", 3),
                new Car("efg", 0)
        );

        printGameResult(cars);

        String output = outputStream.toString().trim();
        assertThat(output).contains("abc : --");
        assertThat(output).contains("cde : ---");
        assertThat(output).contains("efg :");
    }

    @Test
    @DisplayName("우승자 출력(2명 이상) 테스트")
    void printTwoWinners() {
        // given
        List<Car> winners = List.of(
                new Car("abc", 3),
                new Car("cde", 3)
        );

        printWinners(winners);

        String output = outputStream.toString().trim();
        assertThat(output).isEqualTo("최종 우승자 : abc, cde");
    }


    @Test
    @DisplayName("우승자 출력(1명) 테스트")
    void printOneWinner() {
        // given
        List<Car> winners = List.of(
                new Car("abc", 3)
        );

        printWinners(winners);

        String output = outputStream.toString().trim();
        assertThat(output).isEqualTo("최종 우승자 : abc");
    }

}