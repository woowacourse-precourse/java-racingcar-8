package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import racingcar.model.Car;
import racingcar.model.Cars;

public class ConsoleInput {

    private static final String INVALID_MOVE_COUNT = "이동 횟수는 null일 수 없습니다.";
    private static final String INVALID_NUMBER_FORMAT = "이동 횟수는 숫자여야 합니다.";

    public Cars inputCarName() {
        String carName = Console.readLine();

        return splitCarName(carName);
    }

    public int inputCount() {
        String count = Console.readLine();
        if (count == null) {
            throw new IllegalArgumentException(INVALID_MOVE_COUNT);
        }
        try {
            return Integer.parseInt(count);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_NUMBER_FORMAT);
        }
    }

    private static Cars splitCarName(String carName) {
        return new Cars(Arrays.stream(carName.split(","))
                .map(String::trim)
                .filter(ConsoleInput::isNotEmpty)
                .map(Car::new)
                .toList());
    }

    private static boolean isNotEmpty(String name) {
        return !name.isEmpty();
    }

}
