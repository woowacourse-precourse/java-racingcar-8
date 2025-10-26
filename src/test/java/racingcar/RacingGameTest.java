package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RacingGameTest {
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUpStreams() {
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("경주 게임을 생성한다")
    void createRacingGame() {
        List<String> names = List.of("pobi", "woni", "jun");
        int roundCount = 5;

        RacingGame game = new RacingGame(names, roundCount);

        assertThat(game).isNotNull();
    }

    @Test
    @DisplayName("경주 게임 실행 시 실행 결과가 출력된다")
    void playGame() {
        List<String> names = List.of("pobi", "woni");
        int roundCount = 1;
        RacingGame game = new RacingGame(names, roundCount);

        game.play();

        String output = outputStream.toString();
        assertThat(output).contains("실행 결과");
        assertThat(output).contains("pobi :");
        assertThat(output).contains("woni :");
        assertThat(output).contains("최종 우승자");
    }

    @Test
    @DisplayName("단독 우승자가 발표된다")
    void announceSingleWinner() {
        List<String> names = List.of("pobi");
        int roundCount = 1;
        RacingGame game = new RacingGame(names, roundCount);

        game.play();

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi");
    }

    @Test
    @DisplayName("공동 우승자가 쉼표로 구분되어 발표된다")
    void announceMultipleWinners() {
        // 모든 자동차가 0에서 시작하므로 라운드를 진행하지 않으면 모두 공동 우승
        List<String> names = List.of("pobi", "woni", "jun");
        int roundCount = 0;
        RacingGame game = new RacingGame(names, roundCount);

        game.play();

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 :");
        // 공동 우승자는 쉼표로 구분
        assertThat(output.split("최종 우승자 : ")[1]).contains(",");
    }

    @Test
    @DisplayName("자동차 위치가 - 기호로 표시된다")
    void displayCarPosition() {
        List<String> names = List.of("pobi");
        int roundCount = 1;
        RacingGame game = new RacingGame(names, roundCount);

        game.play();

        String output = outputStream.toString();
        // 이름 다음에 " : " 가 오고 그 뒤에 위치 표시
        assertThat(output).containsPattern("pobi : -*");
    }
}