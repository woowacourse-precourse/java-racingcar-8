package racingcar.presentation.view;

public class OutputView {
    private OutputView() {
    }

    public static void printHistoryHeader() {
        System.out.println("실행 결과");
    }

    public static void printHistory(String name, String progress) {
        System.out.println(name + " : " + progress);
    }

    public static void printLineBreak() {
        System.out.println();
    }

    public static void printWinner(String winnerNames) {
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
