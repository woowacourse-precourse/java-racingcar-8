package racingcar.view;

import racingcar.snapshot.CurrentRaceStatus;
import racingcar.snapshot.WinnerList;

public class OutputView {
    private static final String ROUND_RESULT_OUTPUT_MESSAGE = "실행 결과";
    private static final String WINNER_OUTPUT_MESSAGE = "최종 우승자 : ";

    public void printRoundResultMessage() {
        System.out.println("\n" + ROUND_RESULT_OUTPUT_MESSAGE);
    }

    public void printCurrentRaceStatus(CurrentRaceStatus currentStatus) {
        System.out.println(currentStatus.format());
        System.out.println();
    }

    public void printWinner(WinnerList winners) {
        System.out.println(WINNER_OUTPUT_MESSAGE + winners.format());
    }
}
