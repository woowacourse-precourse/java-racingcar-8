package racingcar.view;

import java.util.List;

public class OutputView {
    private static final String ROUND_RESULT_OUTPUT_MESSAGE = "실행 결과";
    private static final String WINNER_OUTPUT_MESSAGE = "최종 우승자 : ";
    private static final String DELIMITER = ",";

    public void PrintRoundResultMessage() {
        System.out.println("\n" + ROUND_RESULT_OUTPUT_MESSAGE);
    }

    // TODO : CurrentRaceStatus 완성 후, 각 자동차의 이름과 이동 거리를 출력하도록 구현 예정.
    public void PrintCurrentRaceStatus() {
        // ex) pobi : --, jun : ---
    }

    public void printWinner(List<String> winners) {
        String result = WINNER_OUTPUT_MESSAGE + String.join(DELIMITER, winners);
        System.out.println();
    }
}
