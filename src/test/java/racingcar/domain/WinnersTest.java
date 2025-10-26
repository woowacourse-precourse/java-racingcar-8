package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.strategy.MoveStrategy;

class WinnersTest {

    List<Car> cars;

    @BeforeEach
    void setUp() {
        MoveStrategy mustGo = () -> true;
        Car car1 = new Car(mustGo, "car1");
        Car car2 = new Car(mustGo, "car2");

        cars = List.of(car1, car2);
    }

    @Test
    @DisplayName("우승자 이름 출력 테스트")
    void winnersToStringTest() {
        // given
        String expected = "car1, car2";
        Winners winners = new Winners(cars);

        // when

        // then
        assertThat(winners.toString()).isEqualTo(expected);
    }
}
