package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest extends NsTest {

    @Test
    @DisplayName("중복된 자동차 이름이 있을 경우 예외가 발생한다.")
    void createCars_With_Duplicate_Names_Throws_Exception() {
        // given
        String input = "pobi,woni,pobi";

        // when & then
        assertThatThrownBy(() -> new Cars(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("단독 우승자를 올바르게 찾는다.")
    void findWinners_Returns_Single_Winner() {

        Cars cars = new Cars("pobi,woni");

        assertRandomNumberInRangeTest(
                cars::moveAll,
                4, 3
        );

        List<String> winners = cars.findWinners();
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승자를 올바르게 찾는다.")
    void findWinners_Returns_Multiple_Winners() {
        Cars cars = new Cars("pobi,woni,jun");

        assertRandomNumberInRangeTest(
                cars::moveAll,
                5, 1, 8 // pobi 1칸, woni 0칸, jun 1칸
        );

        List<String> winners = cars.findWinners();

        assertThat(winners).containsExactly("pobi", "jun");
    }

    @Test
    @DisplayName("모두가 0칸 전진했을 경우 모두가 우승자이다.")
    void findWinners_Returns_All_Winners_When_All_Stop() {
        Cars cars = new Cars("pobi,woni,jun");

        assertRandomNumberInRangeTest(
                cars::moveAll,
                1, 2, 3 // 모두 정지
        );

        List<String> winners = cars.findWinners();
        assertThat(winners).containsExactly("pobi", "woni", "jun");
    }

    @Override
    protected void runMain() {
    }
}
