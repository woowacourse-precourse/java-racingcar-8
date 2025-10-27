package racingcar;

import java.util.List;

public class ConsoleOutput {
    public void printCarStatus(Car car) {
        String distance = "-".repeat(car.getPosition());
        System.out.println(car.getName() + " : " + distance);
    }

    public void printRoundSeparator() {
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        String result = String.join(", ", winners);
        System.out.println("최종 우승자 : " + result);
    }

    public void printRaceStart() {
        System.out.println();
        System.out.println("실행 결과");
    }
}
