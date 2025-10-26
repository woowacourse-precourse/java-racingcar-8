package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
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

    Participants participants;

    @BeforeEach
    void setUp() {
        MoveStrategy mustMove = () -> true;
        List<Car> carList = Stream.of("pobi", "woni", "jun")
                .map(name -> new Car(mustMove, name))
                .toList();
        participants = new Participants(carList);
    }

    @DisplayName("경주 생성 성공")
    @Test
    void generateRaceTest() {
        // given
        int round = 10;
        // when
        // then
        assertThatCode(() -> new Race(participants, round)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(ints = {
            -1,
            0,
            1001
    })
    @DisplayName("경주 생성 실패 - 시도 횟수가 1보다 작거나, 1000 보다 큼")
    void generateRaceFailTest(int round) {
        // given
        // when
        // then
        assertThatThrownBy(() -> new Race(participants, round)).isExactlyInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("경주 시작 및 기록 성공")
    void raceStartTest() {
        // given
        String expected = """
                pobi : -
                woni : -
                jun : -
                
                pobi : --
                woni : --
                jun : --
                
                """;

        Race race = new Race(participants, 2);

        //when
        race.start();

        //then
        assertThat(race.getRecorder().toString()).isEqualTo(expected);
    }
}
