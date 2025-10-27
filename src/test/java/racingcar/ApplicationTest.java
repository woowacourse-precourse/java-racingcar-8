package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;
    private static final int ZERO = 0;
    private static final int MOVE = 4;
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
    @DisplayName("단일 라운드: pobi 전진, woni 정지")
    void 단일라운드_전진_정지() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("실행 결과");
                    assertThat(output()).contains("pobi : -");
                    assertThat(output()).contains("woni : ");
                    assertThat(output()).contains("최종 우승자 : pobi");
                },
                MOVE, STOP // pobi=4(전진), woni=3(정지)
        );
    }

    @Test
    @DisplayName("여러 라운드: 공동 우승자 발생(입력 순서 유지)")
    void 여러라운드_공동우승자() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "3");

                    // 라운드 출력이 누적되므로 일부 스냅샷만 확인
                    assertThat(output()).contains("pobi : -");   // 1라운드 이후
                    assertThat(output()).contains("pobi : --");  // 2라운드 이후
                    assertThat(output()).contains("최종 우승자 : pobi, jun"); // 공동 우승
                },
                // round1:  pobi  woni  jun
                MOVE,      STOP,  MOVE,
                // round2:
                MOVE,      MOVE,  STOP,
                // round3:
                STOP,      STOP,  MOVE
        );
    }

    @Test
    @DisplayName("무전진 시 동점 처리(둘 다 정지)")
    void 무전진_동점우승() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("pobi : ");
                    assertThat(output()).contains("woni : ");
                    assertThat(output()).contains("최종 우승자 : pobi, woni");
                },
                ZERO, STOP // 둘 다 <4 → 둘 다 정지
        );
    }

    @Test
    @DisplayName("이름 트리밍 허용 및 정상 동작")
    void 이름_트리밍_허용() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("  pobi  ,   woni  ", "1");
                    assertThat(output()).contains("pobi :"); // 앞뒤 공백 제거되어 출력
                    assertThat(output()).contains("woni :");
                },
                MOVE, STOP
        );
    }

    @Test
    @DisplayName("이름 길이 5자 초과 예외")
    void 이름_길이초과_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "1")) // 'javaji'는 6자
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("빈 이름(공백만) 예외")
    void 빈이름_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,  ,jun", "2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("시도 횟수 검증: 0/음수/숫자 아님 → 예외")
    void 시도횟수_검증() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "abc"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
