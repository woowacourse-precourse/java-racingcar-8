package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OutputView 출력 테스트")
class OutputViewTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    void setUpOutputCapture() {
        System.setOut(new PrintStream(outputStream));
    }

    String getOutput() {
        return outputStream.toString().trim();
    }

    @Nested
    @DisplayName("printRoundResult() 메서드는")
    class Describe_printRoundResult {

        @Test
        @DisplayName("각 자동차의 이름과 이동 상태를 출력한다.")
        void it_prints_each_car_status_per_round() {
            // Given
            setUpOutputCapture();
            Car pobi = new Car("pobi");
            pobi.move(4);
            Car jun = new Car("jun");

            List<Car> cars = List.of(pobi, jun);

            // When
            OutputView.printRoundResult(cars);

            // Then
            String output = getOutput();
            assertThat(output).contains("pobi : -");
            assertThat(output).contains("jun :");
        }
    }

    @Nested
    @DisplayName("printFinalWinners() 메서드는")
    class Describe_printFinalWinners {

        @Test
        @DisplayName("우승자 목록을 쉼표로 구분해 출력한다.")
        void it_prints_winners_with_commas() {
            // Given
            setUpOutputCapture();
            List<String> winners = List.of("pobi", "jun");

            // When
            OutputView.printFinalWinners(winners);

            // Then
            String output = getOutput();
            assertThat(output).isEqualTo("최종 우승자 : pobi, jun");
        }
    }
}
