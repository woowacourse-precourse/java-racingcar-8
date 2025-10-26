package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 자동차_이름이_비어있으면_예외발생() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,,woni", "1"))
                    .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 자동차_이름이_공백일때_예외발생() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi, ,woni", "1"))
                    .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도할_횟수가_0이면_예외발생() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,woni,jun", "0"))
                    .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 시도할_횟수가_음수이면_예외발생() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,woni,jun", "-2"))
                    .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 우승한_자동차가_한개() {
        Map<String, Integer> carMap = new HashMap<>();

        carMap.put("pobi", 3);
        carMap.put("woni", 1);
        carMap.put("jason", 2);

        Output output = new Output(carMap);
        List<String> winner = output.getWinner();

        assertThat(winner.getFirst()).isEqualTo("pobi");
    }

    @Test
    void 우승한_자동차가_여러개() {
        Map<String, Integer> carMap = new HashMap<>();

        carMap.put("pobi", 3);
        carMap.put("woni", 1);
        carMap.put("jason", 3);

        Output output = new Output(carMap);
        List<String> finalWinner = output.getWinner();
        var result = String.join(", ", finalWinner);
        assertThat("최종 우승자 : " + result)
                .isEqualTo("최종 우승자 : pobi, jason");
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
