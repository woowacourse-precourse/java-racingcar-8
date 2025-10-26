package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.service.RaceService;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;
    private static final RaceService service = new RaceService();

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
    @DisplayName("우승자가 없는 경우")
    void NoWinner() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("최종 우승자 :");
                },
                STOP, STOP
        );
    }

    @Test
    @DisplayName(", 없이 입력된 경우")
    void noComma() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi javaji", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Test
    @DisplayName("경기 횟수가 null 혹은 Empty인 경우")
    void CarNameNullOrEmpty() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("", "5"));
        assertEquals("Null 혹은 공백 문자가 포함되었습니다.", ex.getMessage());
    }

    @Test
    @DisplayName("자동차 이름 길이가 5를 초과한 경우")
    void CarNameOverLength() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("overLength", "5"));
        assertEquals("자동차 이름은 5이하만 가능합니다.", ex.getMessage());
    }

    @Test
    @DisplayName("자동차 이름이 중복됨")
    void CarNameSameName() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("test, test", "5"));
        assertEquals("자동차 이름은 중복될 수 없습니다.", ex.getMessage());
    }

    @Test
    @DisplayName("자동차 경주 최대 경기 횟수를 넘김")
    void CarRaceOver() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("car", "11"));
        assertEquals("최대 경주 횟수는 10회입니다.", ex.getMessage());
    }

    @Test
    @DisplayName("자동차 경주 입력 값이 음수")
    void CarRaceInputNegative() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("car", "-1"));
        assertEquals("경기 횟수는 1회 이상이여야 합니다.", ex.getMessage());
    }

    @Test
    @DisplayName("자동차 경주 입력 값이 0")
    void CarRaceInputZero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("car", "0"));
        assertEquals("경기 횟수는 1회 이상이여야 합니다.", ex.getMessage());
    }


    @Test
    @DisplayName("자동차 경주 횟수는 숫자만 가능")
    void CarRaceInputOnlyNumber() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("car", "error"));
        assertEquals("숫자가 아니거나 숫자가 너무 큽니다.", ex.getMessage());
    }

    @Test
    @DisplayName("자동차 경주 횟수 오버플로우")
    void CarRaceInputNumberOverFlow() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.init("car", "1000000000000000000"));
        assertEquals("숫자가 아니거나 숫자가 너무 큽니다.", ex.getMessage());
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
