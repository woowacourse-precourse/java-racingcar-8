package racingcar.presentation.view;

import static racingcar.constants.OutputViewMessage.INPUT_CAR_NAME_GUIDANCE;
import static racingcar.constants.OutputViewMessage.INPUT_ROUND_COUNT_GUIDANCE;
import static racingcar.constants.OutputViewMessage.PRINT_ROUND_RESULT_GUIDANCE;
import static racingcar.constants.OutputViewMessage.PRINT_WINNER_PREFIX;

import java.util.List;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingCarSnapshot;
import racingcar.domain.RoundHistory;

public class ConsoleOutputView implements OutputView {
    private static final String MULTIPLE_WINNER_STRING_JOINER = ", ";
    private static final String NAME_DISTANCE_DELIMITER = " : ";
    private static final String DISTANCE_MARKER = "-";
    private static final String EMPTY = "";

    @Override
    public void printInputCarNamesGuidance() {
        println(INPUT_CAR_NAME_GUIDANCE.getMessage());
    }

    @Override
    public void printInputRoundCountGuidance() {
        println(INPUT_ROUND_COUNT_GUIDANCE.getMessage());
    }

    @Override
    public void printRoundResults(List<RoundHistory> roundHistories) {
        println(PRINT_ROUND_RESULT_GUIDANCE.getMessage());
        for (RoundHistory roundHistory : roundHistories) {
            printRoundResult(roundHistory);
        }
    }

    @Override
    public void printWinner(List<RacingCar> winners) {
        print(PRINT_WINNER_PREFIX.getMessage());
        List<String> carNames = winners.stream()
                .map(car -> car.showCarName().toString())
                .toList();
        String winnerNames = String.join(MULTIPLE_WINNER_STRING_JOINER, carNames);
        print(winnerNames);
    }

    private void printRoundResult(RoundHistory roundHistory) {
        for (RacingCarSnapshot history : roundHistory.getHistories()) {
            print(history.getCarName().toString());
            print(NAME_DISTANCE_DELIMITER);
            println(buildDistanceMarker(history.getDistance()));
        }
        printEmptyLine();
    }

    private String buildDistanceMarker(int count) {
        return DISTANCE_MARKER.repeat(count);
    }

    private void printEmptyLine() {
        println(EMPTY);
    }

    private void println(String message) {
        System.out.println(message);
    }

    private void print(String message) {
        System.out.print(message);
    }
}
