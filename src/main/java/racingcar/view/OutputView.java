package racingcar.view;

public class OutputView {
    public void printResultMessage() {
        System.out.println("\n");
        System.out.println("실행 결과");
    }

    public void printCarStatus(String carStatus) {
        System.out.println(carStatus);
    }

    public  void printWinners(String winnerList) {
        System.out.println("최종 우승자 : " + winnerList);
    }
}