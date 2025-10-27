package racingcar;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RaceTest {
    private Validator testValidator;
    private List<String> testEntry = List.of("minju", "pobi");
    private Race testRace;
    private TestGenerator testGenerator;

    @BeforeEach
    void setUp() {
        testValidator = new Validator();
        testGenerator = new TestGenerator();
        testRace = new Race(testEntry, testValidator, testGenerator);
    }

    @DisplayName("문자열 배열을 받아서 자동차 리스트로 저장한다.")
    @Test
    void 레이스게임_생성_테스트() {
        Race constructorTest = new Race(testEntry, testValidator, testGenerator);

        for (int i = 0; i < testEntry.size(); i++) {
            String carName = constructorTest.lineUp().get(i).name();
            String entryName = testEntry.get(i);
            assertThat(carName).isEqualTo(entryName);
        }
    }

    @DisplayName("라운드를 진행하며 각 자동차에 무작위 수를 제공한다.")
    @Test
    void 레이스게임_라운드진행_전진_테스트() {
        testGenerator.setForward();
        testRace.doRound();
        for (Car car : testRace.lineUp()) {
            assertThat(car.position()).isEqualTo(1);
        }
    }

    @Test
    void 레이스게임_라운드진행_정지_테스트() {
        testGenerator.setStop();
        testRace.doRound();
        for (Car car : testRace.lineUp()) {
            assertThat(car.position()).isEqualTo(0);
        }
    }

    @DisplayName("모든 라운드 후 가장 위치가 큰 사람을 결정한다.")
    @Test
    void 우승자결정_단독우승_테스트() {
        testGenerator.setForwardOnlyOne();
        testRace.doRound();
        List<String> winnerNames = testRace.winners();
        for (String winnerName : winnerNames) {
            assertThat(winnerName).isEqualTo("minju");
        }
    }

    @Test
    void 우승자결정_공동우승_테스트() {
        testGenerator.setForward();
        testRace.doRound();
        List<String> winnerNames = testRace.winners();
        for (int i = 0; i < testEntry.size(); i++) {
            assertThat(winnerNames.get(i)).isEqualTo(testEntry.get(i));
        }
    }
}
