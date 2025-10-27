package racingcar.view;

import java.util.List;
import racingcar.model.CarInfo;

public class OutputView {
    public void printResultHeader() {
        System.out.println("실행 결과");
    }

    public void printCurrentLocation(String name, int location) {
        System.out.println(name + " : " + location);
    }

    public void printWinners(List<CarInfo> winners) {
        List<String> winnerNames = winners.stream().map(CarInfo::name).toList();
        System.out.print("최종 우승자 : " + String.join(", ", winnerNames));
    }
}
