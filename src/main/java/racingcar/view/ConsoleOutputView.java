package racingcar.view;

import java.util.List;
import racingcar.domain.dto.CarStatus;
import racingcar.domain.dto.RoundResult;

public class ConsoleOutputView implements OutputView {

    @Override
    public void printStartMessage() {
        System.out.println("\n실행 결과");
    }

    @Override
    public void printRoundResult(RoundResult roundResult) {
        for (CarStatus status : roundResult.carStatuses()) {
            System.out.println(status.name() + " : " + "-".repeat(status.distance()));
        }
        System.out.println();
    }

    @Override
    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
