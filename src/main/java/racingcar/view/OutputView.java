package racingcar.view;

import java.util.List;

public class OutputView {

    public void printResultHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRoundResult(String roundResult) {
        System.out.println(roundResult);
    }

    public void printWinners(List<String> winners) {
        String joinedNames = String.join(", ", winners);
        String result = "최종 우승자 : " + joinedNames;
        System.out.println(result);
    }
}
