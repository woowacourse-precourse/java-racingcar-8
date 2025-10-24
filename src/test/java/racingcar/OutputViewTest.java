package racingcar;

import static racingcar.OutputView.printGameResult;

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

}