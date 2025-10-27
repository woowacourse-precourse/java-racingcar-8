package racingcar.view;

import java.util.List;

public class OutputView {
    public void printStatus(List<String> carNames, int[] status) {
        for (int i = 0; i < status.length; i++) {
            System.out.println(String.format("%s : %s",
                    carNames.get(i), "-".repeat(status[i])));
        }
        System.out.println();
    }

    public void printWinner(List<String> winners) {
        String result = String.join(", ", winners);
        System.out.println(String.format("최종 우승자 : %s", result));
    }
}
