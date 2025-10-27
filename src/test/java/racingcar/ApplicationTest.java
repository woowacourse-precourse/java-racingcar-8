package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    private static final int T = 4; // 전진 임계값(>=4 전진)
    private static final int M = 3; // 정지(<4)

    @Test
    void 기능_테스트_1() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    void 기능_테스트_2() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,test1,test2", "4");
                    // 원하는 출력이 맞게 포맷도 "이름 : ---" 으로 맞춰져 있어야 합니다.
                    assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                },
                // R1: pobi, woni, test1, test2
                4, 3, 4, 3,
                // R2:
                0, 9, 5, 3,
                // R3:
                7, 7, 2, 4,
                // R4:
                3, 3, 3, 9
        );
    }

    // 1) 단일 라운드, 2대: 기본 동작
    @Test
    void 기능_단일라운드_이동과정_및_우승자() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains(
                            "실행 결과",
                            "pobi : -",    // 4 → 전진
                            "woni : ",     // 3 → 정지
                            "최종 우승자 : pobi"
                    );
                },
                T, M // pobi, woni
        );
    }

    // 2) 여러 라운드, 3대: 라운드 진행 및 최종 상태 검증
    @Test
    void 기능_다중라운드_최종상태검증() {
        // 3대 × 3회 = 9개 시퀀스
        // R1: pobi(4), woni(3), jun(4) -> - /   / -
        // R2: pobi(0), woni(9), jun(3) ->   / - /
        // R3: pobi(7), woni(7), jun(2) -> - / - /
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "3");
                    // 최종: pobi(2), woni(2), jun(1) → 공동우승: pobi, woni
                    assertThat(output()).contains(
                            "pobi : --",
                            "woni : --",
                            "jun : -",
                            "최종 우승자 : pobi, woni"
                    );
                },
                // R1
                4, 3, 4,
                // R2
                0, 9, 3,
                // R3
                7, 7, 2
        );
    }

    // 3) 복수 우승자(동점) 검증
    @Test
    void 기능_복수우승자() {
        // 2대 × 2회 = 4개
        // R1: pobi(4) -, woni(4) -
        // R2: pobi(3) , woni(3)  (둘 다 정지) → 동점
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "2");
                    assertThat(output()).contains(
                            "pobi : -",
                            "woni : -",
                            "최종 우승자 : pobi, woni"
                    );
                },
                4, 4, 3, 3
        );
    }

    // 4) 전원 정지(모두 <4) → 전원 공동 우승
    @Test
    void 기능_전원정지_공동우승() {
        // 3대 × 1회 = 3개 (모두 3)
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "1");
                    assertThat(output()).contains(
                            "pobi : ",
                            "woni : ",
                            "jun : ",
                            "최종 우승자 : pobi, woni, jun"
                    );
                },
                M, M, M
        );
    }

    // 5) 입력 트리밍 동작 (이름 공백 트리밍 확인)
    @Test
    void 기능_이름_트리밍() {
        // 2대 × 1회 = 2개
        assertRandomNumberInRangeTest(
                () -> {
                    run("  pobi ,  woni  ", "1");
                    assertThat(output()).contains(
                            "pobi : -",
                            "woni : ",
                            "최종 우승자 : pobi"
                    );
                },
                T, M
        );
    }

    // 6) 이름 길이 경계(5자 허용) 정상 동작
    @Test
    void 기능_이름길이_경계값_허용() {
        // abcde(5자), woni
        assertRandomNumberInRangeTest(
                () -> {
                    run("abcde,woni", "1");
                    assertThat(output()).contains(
                            "abcde : -",
                            "woni : ",
                            "최종 우승자 : abcde"
                    );
                },
                T, M
        );
    }

    // 7) 다수 라운드(성능/안정) 간단 검증
    @Test
    void 기능_다수라운드_간단검증() {
        // 2대 × 5회 = 10개
        // pobi만 계속 전진, woni는 계속 정지
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "5");
                    assertThat(output()).contains(
                            "pobi : -----",
                            "woni : ",
                            "최종 우승자 : pobi"
                    );
                },
                T, M,  T, M,  T, M,  T, M,  T, M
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
    void 예외_이름_빈문자열() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_이름_공백만() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("   ", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_이름_길이초과_단일() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("abcdef", "1")) // 6자 > 5자
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_이름_길이초과_복수중하나() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji", "1")) // javaji 6자
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_이름_연속쉼표로_빈토큰발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,,woni", "1")) // 빈 이름 존재
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_이름_트림후_빈토큰() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,   ", "1")) // 두번째가 공백→trim 후 빈
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // === 시도 횟수 예외 ===

    @Test
    void 예외_횟수_정수아님() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "abc"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_횟수_0() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_횟수_음수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // === 형식 에러 ===

    @Test
    void 예외_이름목록_쉼표없음_단일이름허용안할때() {
        // 정책상 "단일 이름"도 허용한다면 이 테스트는 삭제/수정하세요.
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi woni", "1")) // 쉼표 없이 공백만
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
