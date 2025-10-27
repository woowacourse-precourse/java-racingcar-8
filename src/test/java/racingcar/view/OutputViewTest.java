package racingcar.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.Record;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

    private final OutputView outputView = new OutputView();
    private final PrintStream defaultOut = System.out;

    @AfterEach
    void tearDown() {
        System.setOut(defaultOut);
    }

    @Test
    void 라운드_결과를_형식에_맞게_출력한다() {
        Car pobi = Car.of("pobi");
        Car woni = Car.of("woni");

        Record record = Record.of();
        record.addScore(pobi, 2);
        record.addScore(woni, 0);

        String output = capture(() -> outputView.printReport(List.of(record)));

        assertThat(output)
                .contains("실행 결과")
                .contains("pobi : --")
                .contains("woni : ");
    }

    @Test
    void 우승자_한_명을_CSV_문자열로_표시한다() {
        String output = capture(() -> outputView.printWinners(List.of("pobi")));

        assertThat(output).contains("최종 우승자 : pobi");
    }

    @Test
    void 우승자_목록을_CSV_문자열로_표시한다() {
        String output = capture(() -> outputView.printWinners(List.of("pobi", "woni")));

        assertThat(output).contains("최종 우승자 : pobi, woni");
    }

    private String capture(Runnable action) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        action.run();
        return out.toString();
    }
}
