package racingcar.view;

import java.util.List;

public class OutputView {
    public static void printAskNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public static void printAskAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public static void printResultTitle() {
        System.out.println("실행 결과");
    }

    public static void printRound(List<String> lines) {
        for (String s : lines) {
            System.out.println(s);
        }
        System.out.println();
    }

    public static void printWinners(List<String> names) {
        System.out.println(joinWinners(names));
    }

    static String joinWinners(List<String> names) {
        return "최종 우승자 : " + String.join(", ", names);
    }
}
