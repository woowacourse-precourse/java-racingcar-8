package racingcar;

import java.util.ArrayList;
import java.util.List;

public class OutputView {
    private final String progress = "-";

    StringBuilder sb = new StringBuilder();

    public void raceStart() {
        System.out.println("\n실행 결과");
    }

    public void showRoundResult(List<Car> cars) {
        for (Car car : cars) {
            sb.append(car.name()).append(" : ");
            sb.append(progress.repeat(car.position()));
            System.out.println(sb);
            sb.setLength(0);
        }
        System.out.println();
    }

    public void showWinners(List<Car> winners) {
        List<String> winnerNames = new ArrayList<>();
        for(Car car : winners) {
            winnerNames.add(car.name());
        }
        sb.append("최종 우승자 : ");
        sb.append(String.join(", ", winnerNames));
        System.out.println(sb);
        sb.setLength(0);
    }
}
