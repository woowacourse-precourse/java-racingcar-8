package racingcar;

import static racingcar.OutputView.printGameResult;
import static racingcar.OutputView.printWinners;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutputViewTest {

    @Test
    @DisplayName("실행 결과 출력 테스트")
    void printResult() {
        // given
        List<Car> cars = List.of(
                new Car("abc", 2),
                new Car("cde", 3),
                new Car("efg", 0)
        );

        printGameResult(cars);
    }

    @Test
    @DisplayName("우승자 출력(2명 이상) 테스트")
    void printTwoWinners() {
        // given
        List<Car> winners = List.of(
                new Car("abc", 3),
                new Car("cde", 3)
        );

        printWinners(winners);
    }


    @Test
    @DisplayName("우승자 출력(1명) 테스트")
    void printOneWinner() {
        // given
        List<Car> winners = List.of(
                new Car("abc", 3)
        );

        printWinners(winners);
    }

}