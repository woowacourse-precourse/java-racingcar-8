package racingcar.view;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.Cars;

class ConsoleOutputTest {

    @Test
    @DisplayName("전진한 만큼 '-'가 출력된다")
    void printResultToList() throws Exception {
        //given
        Car car1 = new Car("zmz");
        Cars cars = new Cars(List.of(car1));
        ConsoleOutput consoleOutput = new ConsoleOutput();

        //when & then
        for (int i = 0; i < 5; i++) {
            car1.move(() -> true);
            consoleOutput.printResult(cars);
        }
    }
}