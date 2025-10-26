package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class OutputWriter {

    // 라운드별 결과
    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(formatCarStatus(car));
        }
        System.out.println();
    }

    private String formatCarStatus(Car car) {
        String positionMarker = "-".repeat(car.getPosition());
        return car.getName() + " : " + positionMarker;
    }

    // 최종 우승자 출력
    public void printFinalWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}