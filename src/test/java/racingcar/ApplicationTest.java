package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.message.OutputMessage;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("통합: 2대•1회 시도, 랜덤 [4,3] -> pobi 1칸 전진•단독 우승")
    void e2e_singleWinner_oneRound() {
        // Randoms.pickNumberInRange(0, 9) 호출 순서대로 4, 3을 리턴하게 고정
        assertRandomNumberInRangeTest(() -> {
            run("pobi,woni", "1"); // 입력 1) 자동차 이름, 2) 시도 횟수

            // 안내 문구 및 실행 헤더
            assertThat(output()).contains(OutputMessage.INPUT_GUIDE_CAR_NAME.getMessage());
            assertThat(output()).contains(OutputMessage.INPUT_GUIDE_TRY_COUNT.getMessage());
            assertThat(output()).contains(OutputMessage.OUTPUT_RESULT_TITLE.getMessage());

            // 차수별 진행 상황: pobi는 "-", woni는 정지
            assertThat(output()).contains("pobi : -");
            assertThat(output()).contains("woni : ");

            // 최종 우승자
            assertThat(output()).contains("최종 우승자 : pobi");

        }, MOVING_FORWARD, STOP);
    }

    @Test
    @DisplayName("통합: 2대·1회 시도, 랜덤 [4,4] → 공동 우승")
    void e2e_coWinners_oneRound() {
        // 두 차량 모두 전진하며 공동 우승 검증
        assertRandomNumberInRangeTest(() -> {
            run("pobi,woni", "1");

            assertThat(output()).contains(OutputMessage.OUTPUT_RESULT_TITLE.getMessage());
            assertThat(output()).contains("pobi : -");
            assertThat(output()).contains("woni : -");
            assertThat(output()).contains("최종 우승자 : pobi");

        }, MOVING_FORWARD, MOVING_FORWARD);
    }

    @Test
    @DisplayName("통합: 3대·3회 시도, 랜덤 시퀀스 고정으로 흐름·출력 전반 검증")
    void e2e_coWinners_threeRound() {
        assertRandomNumberInRangeTest(() -> {
            run("pobi,woni,jun", "3");

            String out = output();
            assertThat(out).contains("실행 결과");

            // 1차 이후 누적
            assertThat(out).contains("pobi : -");
            assertThat(out).contains("woni :");
            assertThat(out).contains("jun : -");

            // 2차
            assertThat(out).contains("pobi : --");
            assertThat(out).contains("woni : -");
            assertThat(out).contains("jun : -");

            // 3차
            assertThat(out).contains("pobi : --");
            assertThat(out).contains("woni : -");
            assertThat(out).contains("jun : -");

            // 3차 종료 후 공동 우승자
            assertThat(out).contains("최종 우승자 : pobi, woni, jun");
        }, MOVING_FORWARD, STOP, MOVING_FORWARD,   MOVING_FORWARD, MOVING_FORWARD, STOP,   STOP, MOVING_FORWARD, MOVING_FORWARD);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
