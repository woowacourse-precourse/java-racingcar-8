package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

class ParticipantsTest {

    Cars participants1;
    Cars participants2;
    MoveStrategy mustMove = () -> true;
    MoveStrategy mustNotMove = () -> false;

    @BeforeEach
    void setUp() {
        Car pobi = new Car(mustMove, "pobi");
        Car woni = new Car(mustNotMove, "woni");
        Car jun = new Car(mustMove, "jun");

        participants1 = new Cars(List.of(pobi, woni));
        participants2 = new Cars(List.of(pobi, woni, jun));
    }

    @Test
    @DisplayName("전진 1회전 테스트")
    void tryToMoveForEach() {
        // given
        String expected = "pobi : -\nwoni : \n";

        // when
        participants1.tryToMoveForEach();

        // then
        assertThat(participants1.toString()).isEqualTo(expected);
    }

    @Test
    @DisplayName("현재 선두주자 계산 테스트 - 선두 1명")
    void firstRunnerTest() {
        // given
        String expected = "pobi : --\n";

        participants1.tryToMoveForEach();
        participants1.tryToMoveForEach();

        // when
        Cars frontRunner = participants1.frontRunner();

        // then
        assertThat(frontRunner.toString()).isEqualTo(expected);
    }
}
