package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;

public class OutputTest {
    private Output output;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        output = new Output();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void 실행_결과_시작_문구_출력() {
        output.printResultStart();

        assertThat(outputStream.toString()).contains("실행 결과");
    }

    @Test
    void 라운드_결과_출력_형식() {
        Car[] cars = {new Car("pobi"), new Car("woni")};

        output.printRoundResult(cars);

        String result = outputStream.toString();
        assertThat(result).contains("pobi :");
        assertThat(result).contains("woni :");
    }

    @Test
    void 단독_우승자_출력() {
        Car winner = new Car("pobi");
        List<Car> winners = List.of(winner);

        output.printWinners(winners);

        assertThat(outputStream.toString()).isEqualTo("최종 우승자 : pobi\n");
    }

    @Test
    void 공동_우승자_출력() {
        Car winner1 = new Car("pobi");
        Car winner2 = new Car("jun");
        List<Car> winners = List.of(winner1, winner2);

        output.printWinners(winners);

        assertThat(outputStream.toString()).isEqualTo("최종 우승자 : pobi, jun\n");
    }
}
