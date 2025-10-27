package racingcar.ui;

import racingcar.domain.event.OneRoundFinishEvent;
import racingcar.domain.event.OneRoundFinishListener;

import java.util.List;

public class OutputView implements OneRoundFinishListener {

    @Override
    public void onRoundFinish(OneRoundFinishEvent event) {
        event.getCarStatusDtos()
                .forEach(carStatusDto -> {
                    System.out.printf("%s : %s%n", carStatusDto.carName(), "-".repeat(carStatusDto.position()));
                });
        System.out.println();
    }

    public void printRoundResultHeader() {
        System.out.println("\n실행 결과");
    }

    public void printWinners(List<String> winnersNames) {
        System.out.println("최종 우승자 : " + String.join(", ", winnersNames));
    }
}
