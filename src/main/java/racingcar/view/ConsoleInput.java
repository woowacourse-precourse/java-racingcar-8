package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import racingcar.model.Car;
import racingcar.model.Cars;

public class ConsoleInput {

    public Cars inputCarName() {
        String carName = Console.readLine();

        return new Cars(Arrays.stream(carName.split(","))
                .map(String::trim)
                .filter(ConsoleInput::isNotEmpty)
                .map(Car::new)
                .toList());
    }

    public int count() {
        return Integer.parseInt(Console.readLine());
    }

    private static boolean isNotEmpty(String name) {
        return !name.isEmpty();
    }

}
