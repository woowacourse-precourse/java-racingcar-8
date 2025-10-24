package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

class ParticipantsTest {

    Cars participants;
    MoveStrategy mustMove = () -> true;
    MoveStrategy mustNotMove = () -> false;

    @BeforeEach
    void setUp() {
        Car pobi = new Car(mustMove, "pobi");
        Car woni = new Car(mustNotMove, "woni");

        participants = new Cars(List.of(pobi, woni));
    }

    @Test
    @DisplayName("전진 1회전 테스트")
    void tryToMoveForEach() {
        // given
        String expected = "pobi : -\nwoni : \n";

        // when
        participants.tryToMoveForEach();

        // then
        assertThat(participants.toString()).isEqualTo(expected);
    }
}
