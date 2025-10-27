package racingcar.view;

import java.util.List;

public class Output {
    private static final String MSG_RESULT = "실행 결과";
    private static final String MSG_FINAL_WINNER = "최종 우승자";
    private static final String MSG_COLON = " : ";
    private static final String MSG_NEW_LINE = "\n";
    private static final String MSG_REST = ", ";

    public void printAllRounds(List<String> rounds) {
        System.out.println(MSG_RESULT);
        printEachRounds(rounds);
    }

    public void printEachRounds(List<String> rounds) {
        for (String round : rounds) {
            System.out.println(round);
        }
        System.out.print(MSG_NEW_LINE);
    }

    public void printWinners(List<String> winners) {
        System.out.print(MSG_FINAL_WINNER + MSG_COLON);
        for (String winner : winners) {
            System.out.println(winners);
        }
    }
}
