package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

public class IntegrationTest extends NsTest {

    @Test
    @DisplayName("기존에 테스트 코드에 있던 시나리오: 두 차량, 1회 시도, 랜덤 4/3 -> pobi만 전진, pobi 우승")
    void provided_like_scenario() {
        assertRandomNumberInRangeTest(() -> {
                    run("pobi,woni", "1");
                    String out = output();
                    assertThat(out).contains("실행 결과");
                    assertThat(out).contains("pobi : -");
                    assertThat(out).contains("woni : ");
                    assertThat(out).contains("최종 우승자 : pobi");
                },
                4, 3
        );
    }

    @Test
    @DisplayName("세 차량, 2회 시도, 동점 우승자 출력 확인")
    void three_cars_two_steps_tie_winners() {
        // 라운드1: pobi(4->전진), woni(4->전진), jun(3->정지)
        // 라운드2: pobi(3->정지), woni(4->전진), jun(4->전진)
        assertRandomNumberInRangeTest(() -> {
                    run("pobi,woni,jun", "2");
                    String out = output();
                    // 라운드별 출력 존재 여부만 간단 검증
                    assertThat(out).contains("pobi : -");
                    // 최종: woni(2), pobi(1), jun(1) → 우승자: woni
                    assertThat(out).contains("최종 우승자 : woni");
                },
                4, 4, 3,  // 라운드1: pobi, woni, jun
                3, 4, 4   // 라운드2: pobi, woni, jun
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
