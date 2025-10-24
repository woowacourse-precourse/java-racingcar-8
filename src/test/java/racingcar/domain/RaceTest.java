package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.strategy.MoveStrategy;

class RaceTest {

    Cars cars;

    @BeforeEach
    void setUp() {
        MoveStrategy mustMove = () -> true;
        List<Car> carList = Stream.of("pobi", "woni", "jun")
                .map(name -> new Car(mustMove, name))
                .toList();
        cars = new Cars(carList);
    }

    @DisplayName("경주 생성 성공")
    @Test
    void generateRaceTest() {
        // given
        int round = 10;
        // when
        // then
        assertThatCode(() -> new Race(cars, round)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(ints = {
            -1,
            0
    })
    @DisplayName("경주 생성 실패 - 시도 횟수가 자연수가 아님")
    void generateRaceFailTest(int round) {
        // given
        // when
        // then
        assertThatThrownBy(() -> new Race(cars, round)).isExactlyInstanceOf(IllegalArgumentException.class);
    }
}