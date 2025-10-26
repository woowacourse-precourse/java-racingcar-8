package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.RandomMoveStrategy;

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

        List<Car> cars1 = new ArrayList<>();
        cars1.add(pobi);
        cars1.add(woni);
        participants1 = new Participants(cars1);

        List<Car> cars2 = new ArrayList<>();
        cars2.add(pobi);
        cars2.add(woni);
        cars2.add(jun);
        participants2 = new Participants(cars2);
    }

    @Test
    @DisplayName("생성자 검증 예외 테스트 - 빈 리스트, 중복 이름")
    void validateTest() {
        // given
        Car pobi1 = new Car(new RandomMoveStrategy(), "pobi");
        Car pobi2 = new Car(new RandomMoveStrategy(), "pobi");

        // when
        // then
        assertThatThrownBy(() -> new Participants(List.of())).isExactlyInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Participants(List.of(pobi1, pobi2))).isExactlyInstanceOf(IllegalArgumentException.class);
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
        List<Car> frontRunner = participants1.frontRunners();

        // then
        assertThat(frontRunner.size()).isEqualTo(1);
        assertThat(frontRunner.getFirst().getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("현재 선두주자 계산 테스트 - 선두 2명 이상인 경우")
    void firstRunnersTest() {
        // given
        participants2.tryToMoveForEach();

        // when
        List<Car> frontRunner = participants2.frontRunners();

        // then
        assertThat(frontRunner.size()).isEqualTo(2);
        assertThat(frontRunner).map(Car::getName).containsExactly("pobi", "jun");
    }
}
