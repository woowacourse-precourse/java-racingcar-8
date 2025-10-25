package racingcar.view;

import java.util.List;
import racingcar.domain.RacingCars;

public class ConsoleOutputView implements OutputView {
    
    @Override
    public void printStartMessage() {
        System.out.println("\n실행 결과");
    }

    @Override
    public void printRoundResult(RacingCars racingCars) {
        System.out.println(racingCars + "\n");
    }

    @Override
    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
