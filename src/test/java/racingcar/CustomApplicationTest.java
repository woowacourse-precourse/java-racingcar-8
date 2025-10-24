package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

public class CustomApplicationTest extends NsTest {

    private static final int MOVE = 4;
    private static final int STOP = 3;

    /**
     * 1. 성공 케이스
     * 1-1 단일 라운드 정상 실행 (자동차 이동 여부 검증)
     * 1-2 여러 라운드 반복 실행 (누적 이동 거리 반영 검증)
     * 1-3 우승자 여러 명인 경우 출력 검증
     * 2. 예외 케이스
     * 2-1 자동차 이름이 5자를 초과할 때 예외
     * 2-2 자동차 이름이 중복될 때 예외
     * 2-3 시도 횟수가 0 이하일 때 예외
     * 2-4 시도 횟수가 숫자가 아닐 때 예외
     * 2-5 마지막 쉼표로 인해 빈 이름이 포함될 때 예외
     * 2-6 입력값 전체가 공백이거나 비어 있을 때
     * 2-7 시도 횟수가 공백일 때
     */

    // [성공 1] 단일 라운드 정상 실행
    @Test
    void 단일_라운드_정상_실행() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    String result = output();
                    assertThat(result).contains("실행 결과");
                    assertThat(result).contains("pobi : -");
                    assertThat(result).contains("woni : ");
                    assertThat(result).contains("최종 우승자 : pobi");
                },
                MOVE, STOP
        );
    }

    // [성공 2] 여러 라운드 실행 (누적 이동)
    @Test
    void 여러_라운드_누적_이동_확인() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "3");
                    String result = output();
                    assertThat(result).contains("pobi : -");
                    assertThat(result).contains("woni : ---");
                    assertThat(result).contains("최종 우승자 : woni");
                },
                MOVE, MOVE,  // 1라운드
                STOP, MOVE,  // 2라운드
                STOP, MOVE   // 3라운드
        );
    }

    // [성공 3] 우승자 여러 명인 경우
    @Test
    void 우승자_여러명_출력_검증() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,jun", "1");
                    String result = output();
                    assertThat(result).contains("최종 우승자 : pobi, jun");
                },
                MOVE, MOVE  // 둘 다 이동
        );
    }

    // [예외 1] 이름이 5자를 초과할 때
    @Test
    void 이름이_5자를_초과하면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni123", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("자동차의 이름은 5자 이하만 가능합니다")
        );
    }


    // [예외 2] 중복 이름 존재
    @Test
    void 이름이_중복되면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,pobi,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("자동차의 이름은 중복될 수 없습니다")
        );
    }

    // [예외 3] 시도 횟수가 0 이하
    @Test
    void 시도횟수가_0이하이면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도할 횟수는 0보다 큰 정수만 가능합니다")
        );
    }

    // [예외 4] 시도 횟수가 숫자가 아닐 때
    @Test
    void 시도횟수가_숫자가_아니면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "one"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도할 횟수는 0보다 큰 정수만 가능합니다")
        );
    }

    // [예외 5] 마지막 쉼표로 빈 이름 포함
    @Test
    void 마지막_쉼표로_빈이름이_포함되면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("공백이 포함되었습니다")
        );
    }

    // [예외 6] 입력값 전체가 공백이거나 비어 있을 때
    @Test
    void 모든_이름이_공백이거나_비어있으면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",   ,", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("공백이 포함되었습니다")
        );
    }

    // [예외 7] 시도 횟수가 공백일 때
    @Test
    void 시도_횟수가_공백이면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("aaa  ,bb b,cc", ""))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도할 횟수는 비워둘 수 없습니다.")
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }




}
