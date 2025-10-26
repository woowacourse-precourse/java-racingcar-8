package racingcar.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.strategy.MoveStrategy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class OutputViewTest {
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void printExecutionResult_실행결과_메시지_출력() {
        OutputView.printExecutionResult();

        String output = outputStream.toString();
        assertThat(output).contains("실행 결과");
    }

    @Test
    void printRoundResult_자동차_상태_출력() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("crong");
        car1.move(new FixedMoveStrategy(5));
        car2.move(new FixedMoveStrategy(3));

        List<Car> cars = List.of(car1, car2);
        OutputView.printRoundResult(cars);

        String output = outputStream.toString();
        assertThat(output).contains("pobi : -");
        assertThat(output).contains("crong :");
    }

    @Test
    void printWinners_단일_우승자_출력() {
        List<String> winners = List.of("pobi");

        OutputView.printWinners(winners);

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi");
    }

    @Test
    void printWinners_다중_우승자_출력() {
        List<String> winners = List.of("pobi", "crong", "honux");

        OutputView.printWinners(winners);

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi, crong, honux");
    }

    private static class FixedMoveStrategy implements MoveStrategy {
        private final int value;

        public FixedMoveStrategy(int value) {
            this.value = value;
        }

        @Override
        public int generateRandomNumber() {
            return value;
        }
    }
}

