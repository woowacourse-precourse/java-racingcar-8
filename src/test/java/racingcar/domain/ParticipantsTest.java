package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

class ParticipantsTest {

    Participants participants1;
    Participants participants2;
    MoveStrategy mustMove = () -> true;
    MoveStrategy mustNotMove = () -> false;

    @BeforeEach
    void setUp() {
        Car pobi = new Car(mustMove, "pobi");
        Car woni = new Car(mustNotMove, "woni");
        Car jun = new Car(mustMove, "jun");

        List<Car> cars1 = new java.util.ArrayList<>();
        cars1.add(pobi);
        cars1.add(woni);
        participants1 = new Participants(cars1);

        List<Car> cars2 = new java.util.ArrayList<>();
        cars2.add(pobi);
        cars2.add(woni);
        cars2.add(jun);
        participants2 = new Participants(cars2);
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
        participants1.tryToMoveForEach();

        // when
        List<Car> frontRunner = participants1.frontRunner();

        // then
        assertThat(frontRunner.size()).isEqualTo(1);
        assertThat(frontRunner.getFirst().getName()).isEqualTo("pobi");
    }
}
