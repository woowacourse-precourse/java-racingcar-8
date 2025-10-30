package racingcar;

import java.util.List;

public class OutputView {

    public void printRoundResultHeader() {
        System.out.println(Message.ROUND_RESULT_HEADER.getMessage());
    }

    public void printRoundResult(List<String> roundResult) {
        roundResult.forEach(System.out::println);
        System.out.println();
    }

    public void printWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        String outputMessage = String.format(Message.FINAL_WINNER.getMessage(), winners);
        System.out.println(outputMessage);
    }
}
