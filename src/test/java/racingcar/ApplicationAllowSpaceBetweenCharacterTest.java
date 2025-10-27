package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationAllowSpaceBetweenCharacterTest extends NsTest {

    @Test
    void internal_single_space_allowed() {
        // 1라운드: 셋 다 멈춤(3,3) → 출력 형식만 확인
        assertRandomNumberInRangeTest(() -> {
            run("wo ni,pobi,w  e", "1");
            assertThat(output())
                    .contains("경주할 자동차 이름을 입력하세요")
                    .contains("시도할 횟수는 몇 회인가요?")
                    .contains("wo ni : ")
                    .contains("pobi : ")
                    .contains("w  e : ")
                    .contains("최종 우승자");
        }, 3, 3);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
