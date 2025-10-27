package racingcar.view;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.CarGroup;

class ConsoleOutputTest {

    @Test
    @DisplayName("전진한 만큼 '-'가 출력된다")
    void printResultToList() throws Exception {
        //given
        Car car1 = Car.of("zmz");
        CarGroup carGroup = CarGroup.of(List.of(car1));
        ConsoleOutput consoleOutput = new ConsoleOutput();

        //when & then
        for (int i = 0; i < 5; i++) {
            car1.move(() -> true);
            consoleOutput.printResult(carGroup);
        }
    }
}