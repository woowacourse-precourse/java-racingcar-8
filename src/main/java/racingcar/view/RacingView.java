package racingcar.view;

import java.util.List;

import racingcar.constants.MessageConstants;
import racingcar.constants.OutputConstants;
import racingcar.model.Car;

public class RacingView {

    private RacingView() {
        // 유틸리티 클래스이므로 인스턴스 생성 방지
    }

    public static void printCarNameInputMessage() {
        System.out.println(MessageConstants.CAR_NAME_INPUT_MESSAGE.getMessage());
    }

    public static void printAttemptCountInputMessage() {
        System.out.println(MessageConstants.ATTEMPT_COUNT_INPUT_MESSAGE.getMessage());
    }

    public static void printExecutionResultMessage() {
        System.out.println(MessageConstants.EXECUTION_RESULT_MESSAGE.getMessage());
    }

    public static void printRoundResult(final List<Car> cars) {
        for (final Car car : cars) {
            System.out.println(car.getStatusString());
        }
        System.out.println();
    }

    public static void printWinners(final List<String> winners) {
        final String winnerNames = String.join(OutputConstants.WINNER_SEPARATOR.getValue(), winners);
        System.out.println(MessageConstants.FINAL_WINNER_MESSAGE.getMessage() + winnerNames);
    }

    public static void printErrorMessage(final String message) {
        System.out.println(message);
    }
}
