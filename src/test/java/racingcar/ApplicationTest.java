package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.List;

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

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("자동차 이름을 문자열로 입력받는 함수")
    void InputCarNamesTest() {
        //Given
        String input = "pobi,woni,jun";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        //When
        Application app = new Application();
        String result = app.InputCarNames();

        //Then
        assertThat(result).isEqualTo("pobi,woni,jun");
    }

    @Test
    @DisplayName("시도 횟수를 문자열로 입력받는 함수")
    void InputCountTest() {
        //Given
        String input = "2";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        //When
        Application app = new Application();
        int result = app.InputCount();

        //Then
        assertThat(result).isEqualTo(2);
    }

    @Test
    @DisplayName("자동자 이름의 문자열을 ','를 통해 배열에 담는 함수")
    void ParseCarNamesTest() {
        //Given
        String input = "pobi,woni,jun";

        //When
        Application app = new Application();
        List<String> result = app.ParseCarNames(input);

        //Then
        assertThat(result).hasSize(3);
        assertThat(result.get(0)).isEqualTo("pobi");
        assertThat(result.get(1)).isEqualTo("woni");
        assertThat(result.get(2)).isEqualTo("jun");

    }
}
