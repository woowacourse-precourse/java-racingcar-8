package racingcar.view;

import java.util.List;

public class WinnerPrinter {

    public void print(List<String> winners) {
        System.out.println();
        String winnerNames = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
