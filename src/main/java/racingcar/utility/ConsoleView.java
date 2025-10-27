package racingcar.utility;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public final class ConsoleView {

    public static String promptCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    public static String promptMoveCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }

    public static void printRaceStatusHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRaceStatus(List<String> statusLines) {
        for (String line : statusLines) {
            System.out.println(line);
        }
        System.out.println();
    }

    public static void printWinner(List<String> winnerNames) {
        String names = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + names);
    }
}
