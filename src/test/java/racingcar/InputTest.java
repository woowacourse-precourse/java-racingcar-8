package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.model.Racing;

import static org.assertj.core.api.Assertions.assertThat;

public class InputTest {

    @Test
    void 입력_변환_테스트() {
        String names = "pobi,woni,jun";
        String round = "5";

        Racing racing = Racing.fromInput(names, round);

        assertThat(racing.getCars()).hasSize(3);
        assertThat(racing.getCars()).allSatisfy(car ->
                assertThat(car.getName()).isIn("pobi", "woni", "jun")
        );
        assertThat(racing.getRoundCount()).isEqualTo(5);
    }
}
