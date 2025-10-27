package racingcar.view;

import java.util.List;

public class OutputView {
    public void printResultHeader() {
        System.out.println("실행 결과");
    }

    public void printCurrentLocation(String name, int location) {
        System.out.println(name + " : " + location);
    }

    public void printWinners(List<String> winners) {
        System.out.print("최종 우승자 : " + String.join(", ", winners));
    }
}
