package racingcar.view;

import org.junit.jupiter.api.*;
import racingcar.model.Car;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OutputViewTest {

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

    private String captured() {
        return out.toString();
    }

    private String nl() {
        return System.lineSeparator();
    }

    @Test
    @DisplayName("printHeader: 빈 줄 + '실행 결과'를 순서대로 출력한다")
    void printHeader_printsTitleWithLeadingBlankLine() {
        OutputView view = new OutputView();

        view.printHeader();

        String expected = nl() + "실행 결과" + nl();
        assertEquals(expected, captured());
    }

    @Test
    @DisplayName("printRaceStatus: 각 차의 이름과 위치( - 반복 )를 출력하고 마지막에 빈 줄을 출력한다")
    void printRaceStatus_printsCarsAndTrailingBlankLine() {
        Car pobi = new Car("pobi");
        Car crong = new Car("crong");
        Car honux = new Car("honux");

        pobi.moveIfPossible(9);
        pobi.moveIfPossible(9);

        honux.moveIfPossible(9);
        honux.moveIfPossible(9);
        honux.moveIfPossible(9);

        OutputView view = new OutputView();

        view.printRaceStatus(List.of(pobi, crong, honux));

        String expected =
                "pobi : --" + nl() +
                        "crong : "   + nl() +
                        "honux : ---" + nl() +
                        nl();
        assertEquals(expected, captured());
    }

    @Test
    @DisplayName("printFinalWinners: '최종 우승자 : ' 뒤에 이름을 콤마+공백으로 이어 출력한다")
    void printFinalWinners_printsJoinedWinners() {
        OutputView view = new OutputView();

        view.printFinalWinners(List.of("pobi", "honux"));

        String expected = "최종 우승자 : pobi, honux" + nl();
        assertEquals(expected, captured());
    }
}
