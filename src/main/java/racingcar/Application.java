package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.domain.RacingCarGame;
import racingcar.exception.ErrorMessage;

public class Application {
    private static final int CAR_NAME_MAX_LENGTH = 5;
    private static final String INPUT_SEPERATOR = ",";

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        List<String> carNames = Arrays.stream(input.split(INPUT_SEPERATOR))
                .map(String::trim)
                .peek(Application::validateCarNameLength)
                .toList();
        validateDuplicateNames(carNames);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int attemptCount = Integer.parseInt(Console.readLine());
        System.out.println();

        RacingCarGame game = new RacingCarGame(carNames, attemptCount);
        game.play();
        List<String> winners = game.getWinners();
        System.out.println("최종 우승자 : " + String.join(", ", winners));

        System.out.println(carNames);
        System.out.println(attemptCount);
    }

    private static void validateCarNameLength(String name) {
        if (name.isEmpty() || name.length() > CAR_NAME_MAX_LENGTH) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_CAR_NAME_LENGTH.getMessage());
        }
    }

    private static void validateDuplicateNames(List<String> carNames) {
        Set<String> checkedNames = new HashSet<>(carNames);
        if (checkedNames.size() != carNames.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_CAR_NAME.getMessage());
        }
    }
}
