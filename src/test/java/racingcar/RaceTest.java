package racingcar;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.registerCustomDateFormat;

public class RaceTest {
    private Validator testValidator;
    private String[] testEntry = new String[]{"pobi", "minju"};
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

        for (int i = 0; i < testEntry.length; i++) {
            String carName = constructorTest.lineUp().get(i).name();
            String entryName = testEntry[i];
            assertThat(carName).isEqualTo(entryName);
        }
    }

    @DisplayName("라운드를 진행하며 각 자동차에 무작위 수를 제공한다.")
    @Test
    void 레이스게임_라운드진행_전진_테스트() {
        testGenerator.setForward();
        testRace.doRound(testGenerator);
        for(Car car : testRace.lineUp()) {
            assertThat(car.position()).isEqualTo(1);
        }
    }

    @Test
    void 레이스게임_라운드진행_정지_테스트() {
        testGenerator.setStop();
        testRace.doRound(testGenerator);
        for(Car car : testRace.lineUp()) {
            assertThat(car.position()).isEqualTo(0);
        }
    }

    @DisplayName("모든 라운드 후 가장 위치가 큰 사람을 결정한다.")
    @Test
    void 우승자결정_단독우승_테스트() {
        testGenerator.setForwardOnlyOne();
        testRace.doRound(testGenerator);
        List<Car> winners = testRace.winners();
        for(Car car : winners) {
            assertThat(car.name()).isEqualTo("pobi");
        }
    }

    @Test
    void 우승자결정_공동우승_테스트() {
        testGenerator.setForward();
        testRace.doRound(testGenerator);
        List<Car> winners = testRace.winners();
        for(int i = 0; i < testEntry.length; i++) {
            assertThat(winners.get(i).name()).isEqualTo(testEntry[i]);
        }
    }
}
