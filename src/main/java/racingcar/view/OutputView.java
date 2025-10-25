package racingcar.view;

public class OutputView {
    public void printRoundHeader() {
        System.out.println("실행 결과");
    }

    public void printCarStatus(String name, int location) {
        System.out.print(name + " : ");
        for (int i = 0; i < location; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public void printWinners(String winners) {
        System.out.println(winners);
    }
}
