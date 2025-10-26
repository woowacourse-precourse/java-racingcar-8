package racingcar;

import java.util.List;

public class OutputView {
    StringBuilder sb = new StringBuilder();

    public void raceStart() {
        System.out.println("\n실행 결과");
    }

    public void showRoundResult(List<Car> cars) {
        for (Car car : cars) {
            sb.append(car.name()).append(" : ");
            for(int i = 0; i < car.position(); i++) {
                sb.append("-");
            }
            System.out.println(sb);
            sb.setLength(0);
        }
        System.out.println();
    }
}
