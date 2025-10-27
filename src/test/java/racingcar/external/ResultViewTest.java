package racingcar.external;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import racingcar.domain.race.RaceResult;

import static org.assertj.core.api.Assertions.assertThat;

class ResultViewTest {

    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private ResultView resultView;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(output));
        resultView = new ResultView();
    }

    @Test
    @DisplayName("한 라운드에서 자동차의 위치를 출력한다")
    void printSingleRound() {
        var snapshot = new RaceResult.CarSnapshot("a", 3);

        resultView.printRound(snapshot);

        assertThat(output.toString().trim())
                .isEqualTo("a : ---");
    }

    @Test
    @DisplayName("라운드 블록 전체를 출력한다")
    void printRoundBlock() {
        var snapshots = List.of(
                new RaceResult.CarSnapshot("a", 2),
                new RaceResult.CarSnapshot("b", 1)
        );

        resultView.printRoundBlock(snapshots);

        String result = output.toString().trim();
        assertThat(result).contains("a : --");
        assertThat(result).contains("b : -");
    }

    @Test
    @DisplayName("최종 우승자를 출력한다")
    void printWinners() {
        resultView.printWinners(List.of("a", "b"));

        assertThat(output.toString().trim())
                .isEqualTo("최종 우승자 : a, b");
    }

    @Test
    @DisplayName("헤더를 출력한다")
    void printHeader() {
        resultView.printHeader();

        assertThat(output.toString())
                .contains("실행 결과");
    }
}
