package racingcar.infrastructure;

import java.util.List;

public class ConsoleOutputView {
    public void printRacingResults(List<String> results) {
        for (String result : results) {
            System.out.println(result);
        }
        System.out.println();
    }

    public void printWinner(String winnerNames) {
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
