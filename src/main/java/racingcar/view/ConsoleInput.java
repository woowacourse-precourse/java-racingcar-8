package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import racingcar.model.Car;
import racingcar.model.Cars;

public class ConsoleInput {

    private static final String INVALID_MOVE_COUNT = "이동 횟수는 null일 수 없습니다.";
    private static final String INVALID_NUMBER_FORMAT = "이동 횟수는 숫자여야 합니다.";
    private static final String INVALID_NEGATIVE_COUNT = "이동 횟수는 음수일 수 없습니다.";
    private static final String DUPLICATE_CAR_NAME = "자동차 이름은 중복될 수 없습니다.";
    private static final String INVALID_NAME_BLANK = "자동차 이름은 공백일 수 없습니다.";

    public Cars inputCarName() {
        String carName = Console.readLine();

        return splitCarName(carName);
    }

    public int inputCount() {
        String line = Console.readLine();
        if (line.isEmpty()) {
            throw new IllegalArgumentException(INVALID_MOVE_COUNT);
        }
        String count = line.trim();
        if (count.startsWith("-")) {
            throw new IllegalArgumentException(INVALID_NEGATIVE_COUNT);
        }
        try {
            return Integer.parseInt(count);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_NUMBER_FORMAT);
        }
    }

    private static Cars splitCarName(String carName) {
        List<String> carNames = Arrays.stream(carName.split(","))
                .toList();

        validateDuplicateNames(carNames);
        validateNullNames(carNames);

        return new Cars(carNames.stream()
                .map(Car::new)
                .toList());
    }

    private static void validateDuplicateNames(List<String> carNames) {
        HashSet<String> names = new HashSet<>(carNames);
        if (names.size() != carNames.size()) {
            throw new IllegalArgumentException(DUPLICATE_CAR_NAME);
        }
    }

    private static void validateNullNames(List<String> carNames) {
        for (String name : carNames) {
            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException(INVALID_NAME_BLANK);
            }
        }
    }

}
