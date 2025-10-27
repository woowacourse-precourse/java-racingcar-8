package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import java.util.*;

public class RacingGameTest {

    @Test
    @DisplayName("최고 위치 자동차의 이름만 우승자 리스트에 포함된다.")
    void getWinners_shouldReturnCorrectWinners() {
        // given: 위치 조작 가능한 자동차 3대
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun = new Car("jun");
        pobi.moveForward();
        pobi.moveForward();
        jun.moveForward();
        jun.moveForward();
        woni.moveForward();

        List<Car> cars = Arrays.asList(pobi, woni, jun);
        RacingGame game = new RacingGame(cars);

        // when
        List<String> winners = game.getWinners();

        // then: pobi와 jun이 공동 1등이어야 함
        assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
        assertThat(winners).doesNotContain("woni");
    }

}
