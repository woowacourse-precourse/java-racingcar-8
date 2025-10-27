package racingcar.view;

public class OutputView {
    public static void printWinners(String[] winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
