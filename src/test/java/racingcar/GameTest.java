package racingcar;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class GameTest {
    public static RandomNumberGenerator testSimulation;
    public static List<String> testNames;

    public static Game testGame;

    @BeforeAll
    public static void setUpTest() {
        testNames = new ArrayList<String>();
        testNames.add("pobi");
        testNames.add("loopy");
        testNames.add("eddie");
    }

    @BeforeEach
    public void resetRandomNumberGenerator() {
        testSimulation = new RandomNumberGeneratorForTests(1,5,3, 4,4,2, 1,4,3);
    }

    @Test
    public void testSingleSimulation() {
        var testGame = new Game(testNames, testSimulation);

        for (int i = 0; i < 3; i ++){
            testGame.simulateSingleRound();
        }

        assertThat(testGame)
                .extracting("maxDist")
                .isEqualTo(3);
        assertThat(testGame.getCarList())
                .extracting(Car::getDist)
                .containsExactly(1,3,0);
    }

    @Test
    public void testStatusPrint() {
        var testGame = new Game(testNames, testSimulation);

        for (int i = 0; i < 3; i ++){
            testGame.simulateSingleRound();
        }

        // 출력값 확인 (출처: https://velog.io/@rudnf003/Java-%EC%BD%98%EC%86%94%EC%B0%BD-%EC%B6%9C%EB%A0%A5-%ED%85%8C%EC%8A%A4%ED%8A%B8%ED%95%98%EA%B8%B0)
        ByteArrayOutputStream outputMessage  = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputMessage));

        testGame.printGameStatus();

        assertThat(outputMessage.toString())
                .contains("pobi : -", "loopy : ---", "eddie : ");
    }

    @Test
    public void testWinner() {
        var testGame = new Game(testNames, testSimulation);

        // 우승자가 여럿있을 경우 모두 촐력
        assertThat(testGame.getWinnerString().trim())
                .isEqualTo("최종 우승자 : pobi, loopy, eddie");

        // 우승자가 한 명일 때 우승자 이름만 출력
        testGame.simulateSingleRound();
        assertThat(testGame.getWinnerString().trim())
                .isEqualTo("최종 우승자 : loopy");
    }

    // 출력값 확인 후 원상복구
    @AfterEach
    void restoresStreams() {
        System.setOut(System.out); // 원상복귀
    }
}
