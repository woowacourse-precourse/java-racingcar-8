package racingcar.ui;

import java.util.List;
import racingcar.dto.CarStatusDto;

public class OutputView {

    public OutputView() {
    }

    public void printRoundHeader() {
        System.out.println("\n실행 결과");
    }

    public void printRoundResult(List<CarStatusDto> carStatusDtoList) {
        carStatusDtoList.forEach(carStatus -> {
            System.out.println(carStatus.toString());
        });
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
