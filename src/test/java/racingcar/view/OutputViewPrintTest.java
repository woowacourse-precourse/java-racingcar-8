package racingcar.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewPrintTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream out;

    @BeforeEach
    void setUp() {
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("차수별 실행 결과 헤더를 출력한다")
    void printExecutionHeader_printsHeader() {
        OutputView.printExecutionHeader();
        assertThat(out.toString())
                .isEqualTo(System.lineSeparator() + "실행 결과" + System.lineSeparator());
    }

    @Test
    @DisplayName("Cars를 받아 각 자동차 진행 상황을 한 줄씩 출력한다")
    void printProgressOfCars_printsEachLine() {
        Car pobi = new Car("pobi"); pobi.move(); pobi.move(); // --
        Car woni = new Car("woni");                            // (빈)

        Cars cars = Cars.of(List.of(pobi, woni));

        OutputView.printProgressOf(cars);

        String nl = System.lineSeparator();
        String expected =
                "pobi : --" + nl +
                        "woni : "   + nl;

        assertThat(out.toString()).isEqualTo(expected);
    }

    @Test
    @DisplayName("우승자 목록을 출력한다: '최종 우승자 : a, b'")
    void printWinners_printsWinnersLine() {
        OutputView.printWinners(List.of("pobi", "jun"));
        String nl = System.lineSeparator();
        assertThat(out.toString()).isEqualTo("최종 우승자 : pobi, jun" + nl);
    }
}
