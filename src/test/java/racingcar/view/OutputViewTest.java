package racingcar.view;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class OutputViewTest {

    @Test
    void 우승자_조인_형식() {
        String msg = OutputView.joinWinners(List.of("pobi", "jun"));
        assertThat(msg).isEqualTo("최종 우승자 : pobi, jun");
    }
}
