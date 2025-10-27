package racingcar.utility;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import racingcar.dto.CarRacingRecord;
import racingcar.model.Car;

class RankerTest {

    @ParameterizedTest(name = "입력: \"{0}\" -> 기대값: {1}")
    @MethodSource("provideCarsAndWinners")
    @DisplayName("입력된 자동차의 거리를 비교하여 우승자 결정 테스트")
    void updatedCarRecord(List<Car> providedCars, List<String> expectedWinners) {
        List<CarRacingRecord> records = Ranker.updatedCarRecord(providedCars);
        List<String> actualWinner = Ranker.getWinners(records);

        assertThat(actualWinner).containsExactlyElementsOf(expectedWinners);

    }

    private static Stream<Arguments> provideCarsAndWinners() {
        return Stream.of(
            Arguments.of(
                List.of(
                    Car.createCarForTest("pobi", 5),
                    Car.createCarForTest("woni", 3)
                ),
                List.of("pobi")
            ),
            Arguments.of(
                List.of(
                    Car.createCarForTest("pobi", 5),
                    Car.createCarForTest("woni", 5),
                    Car.createCarForTest("jun", 2)
                ),
                List.of("pobi", "woni")
            ),
            Arguments.of(
                List.of(
                    Car.createCarForTest("pobi", 5),
                    Car.createCarForTest("woni", 5)
                ),
                List.of("pobi", "woni")
            )
        );
    }
}