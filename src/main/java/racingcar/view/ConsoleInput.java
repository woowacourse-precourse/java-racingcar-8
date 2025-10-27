package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import racingcar.model.CarGroup;

public class ConsoleInput {

    private static final String INVALID_MOVE_COUNT = "이동 횟수는 null일 수 없습니다.";
    private static final String INVALID_NUMBER_FORMAT = "이동 횟수는 숫자여야 합니다.";
    private static final String INVALID_NEGATIVE_COUNT = "이동 횟수는 음수일 수 없습니다.";

    public CarGroup inputCarName() {
        String carName = Console.readLine();

        return splitCarName(carName);
    }

    public int inputCount() {
        String line = Console.readLine();

        return validateAndParseCount(line);
    }

    private static CarGroup splitCarName(String carName) {
        List<String> carNames = Arrays.asList(carName.split(","));

        return CarGroup.from(carNames);
    }

    private static int validateAndParseCount(String line) {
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

}
