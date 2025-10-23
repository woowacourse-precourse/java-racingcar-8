package racingcar.presentation.view;

import java.util.List;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingCarSnapshot;
import racingcar.domain.RoundHistory;

public class ConsoleOutputView implements OutputView {

    @Override
    public void printInputCarNamesGuidance() {
        println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    @Override
    public void printInputRoundCountGuidance() {
        println("시도할 횟수는 몇 회인가요?");
    }

    @Override
    public void printRoundResults(List<RoundHistory> roundHistories) {
        println("실행 결과");
        for (RoundHistory roundHistory : roundHistories) {
            printRoundResult(roundHistory);
        }
    }

    @Override
    public void printWinner(List<RacingCar> winners) {
        print("최종 우승자 : ");
        List<String> list = winners.stream()
                .map(car -> car.showCarName().toString())
                .toList();
        String join = String.join(", ", list);
        print(join);
    }

    private void printRoundResult(RoundHistory roundHistory) {
        for (RacingCarSnapshot history : roundHistory.getHistories()) {
            print(history.getCarName().toString() + " : ");
            println("-".repeat(history.getDistance()));
        }
        printEmptyLine();
    }

    private void printEmptyLine() {
        println("");
    }

    private void println(String message) {
        System.out.println(message);
    }

    private void print(String message) {
        System.out.print(message);
    }
}
