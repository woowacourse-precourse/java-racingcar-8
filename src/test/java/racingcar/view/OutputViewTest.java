package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class OutputViewTest {

    @Test
    @DisplayName("차수별 실행 결과: '이름 : ---' 형태로 포맷팅한다")
    void formatCarProgress() {
        Car pobi = new Car("pobi");
        pobi.move(); pobi.move(); // position = 2

        String line = OutputView.formatCarProgress(pobi);

        assertThat(line).isEqualTo("pobi : --");
    }

    @Test
    @DisplayName("최종 우승자 문구: '최종 우승자 : pobi, jun' 형태로 포맷팅한다")
    void formatWinners() {
        String msg = OutputView.formatWinners(List.of("pobi", "jun"));

        assertThat(msg).isEqualTo("최종 우승자 : pobi, jun");
    }
}
