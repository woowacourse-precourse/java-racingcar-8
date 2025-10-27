package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RacersTest {

    @DisplayName("객체 생성 성공")
    @ParameterizedTest
    @MethodSource("nameList")
    void of(List<String> nameList) {
        //when
        Racers racers = Racers.of(nameList, new RandomMoveStrategy());

        //then
        assertEquals(nameList.size(), racers.getCars().size());
    }

    @DisplayName("모두 이동 성공")
    @Test
    void signalToMove() {
        //given
        Racers racers = Racers.of(List.of("pobi", "woni", "jun"), () -> true);

        //when
        racers.signalToMove();

        //then
        racers.getCars().forEach(car -> assertEquals(1, car.getPosition()));
    }

    @DisplayName("모두 이동 실패")
    @Test
    void signalToMove_should_fail() {
        //given
        Racers racers = Racers.of(List.of("pobi", "woni", "jun"), () -> false);

        //when
        racers.signalToMove();

        //then
        racers.getCars().forEach(car -> assertEquals(0, car.getPosition()));
    }

    static Stream<Arguments> nameList() {
        return Stream.of(
                Arguments.of(List.of("pobi", "woni", "jun")),
                Arguments.of(List.of("pobi ", " woni", " jun ")),
                Arguments.of(List.of("pobi"))
        );
    }
}