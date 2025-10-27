package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationAllCarsWinnerTest extends NsTest {

    @Test
    void three_cars_two_rounds_all_tie() {
        assertRandomNumberInRangeTest(() -> {
                    run("pobi,woni,jun", "2");
                    assertThat(output())
                            .contains("실행 결과")
                            .contains("pobi : -")
                            .contains("woni : -")
                            .contains("jun : -")
                            .contains("최종 우승자 : pobi, woni, jun");
                },
                // 라운드1: pobi, woni, jun
                4, 4, 3,
                // 라운드2: pobi, woni, jun
                3, 3, 4);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
