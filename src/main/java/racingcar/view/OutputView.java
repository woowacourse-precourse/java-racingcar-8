package racingcar.view;

import java.util.List;

public class OutputView {

    public static void printHeader() {
        System.out.println("\n실행 결과");
    }

    public static void printRoundResult(List<String> results) {
        if (results == null || results.isEmpty()) {
            throw new IllegalArgumentException("출력할 데이터가 없습니다.");
        }
        for (String line : results) {
            System.out.println(line);
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        if (winners == null || winners.isEmpty()) {
            throw new IllegalArgumentException("우승자 데이터가 존재하지 않습니다.");
        }
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
