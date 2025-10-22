package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.common.CarNameSplitter;
import racingcar.validation.CarNameValidator;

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
    void 입력_후_split_테스트() {
        CarNameSplitter carNameSplitter = new CarNameSplitter();

        String input = "   pobi,  woni,   jun ";
        List<String> cars = carNameSplitter.split(input);

        assertThat(cars).containsExactly("pobi", "woni", "jun")
                        .hasSize(3);
    }

    @Test
    void 자동차_이름_공백_및_글자수_제한_테스트() {
        CarNameValidator carNameValidator = new  CarNameValidator();

        // 빈 문자열 포함
        assertThatThrownBy(() -> carNameValidator.validateAll(List.of("pobi", "", "jun")))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("자동자 이름 중 빈 문자열이 있습니다.");

        // 글자 수 6자 이상
        assertThatThrownBy(() -> carNameValidator.validateAll(List.of("pobi", "leostar", "jun")))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("자동차 이름은 5자 이하만 가능합니다.");
    }
}
