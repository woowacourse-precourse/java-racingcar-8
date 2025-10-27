package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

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

    @Test
    @DisplayName("입력이 비어있으면 예외 발생")
    void 빈_입력_예외_테스트() {
        assertThatThrownBy(() -> runException(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름을 하나 이상");
    }

    @Test
    @DisplayName("중복된 이름이 있으면 예외 발생")
    void 중복된_이름_예외_테스트() {
        assertThatThrownBy(() -> runException("pobi,woni,pobi", "1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복된 이름");
    }

    @Test
    @DisplayName("빈 이름(쉼표 연속) 예외 발생")
    void 빈값_예외_테스트() {
        assertThatThrownBy(() -> runException("pobi,,java", "1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 값은 허용되지 않습니다");
    }

    @Test
    @DisplayName("이름 길이 초과(6자 이상) 예외 발생")
    void 이름길이_초과_예외_테스트() {
        assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하만 가능합니다");
    }

    @Test
    @DisplayName("특수문자 포함 예외 발생")
    void 특수문자_포함_예외_테스트() {
        assertThatThrownBy(() -> runException("pobi,car#1", "1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("영문 또는 한글만");
    }

    @Test
    @DisplayName("공백만 있는 이름 예외 발생")
    void 공백만_있는_이름_예외_테스트() {
        assertThatThrownBy(() -> runException("pobi,  ,java", "1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 값은 허용되지 않습니다");
    }

    @Test
    @DisplayName("숫자가 아닌 시도 횟수 예외 발생")
    void 숫자가_아닌_시도_횟수_예외_테스트() {
        assertThatThrownBy(() -> runException("pobi,java", "a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자를 입력");
    }

    @Test
    @DisplayName("한글 이름도 허용")
    void 한글_이름_허용_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("포비,워니", "1");
                    assertThat(output()).contains("포비 : -", "워니 : ", "최종 우승자 : 포비");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
