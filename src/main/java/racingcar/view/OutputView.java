package racingcar.view;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.RacingCars;

public class OutputView {
    public String startMessage() {
        return "\n실행 결과";
    }

    public String roundResult(RacingCars racingCars) {
        StringBuilder sb = new StringBuilder();

        for (Car car : racingCars.getCars()) {
            sb.append(car.getName())
                    .append(" : ")
                    .append(repeatDash(car.getPosition()))
                    .append("\n");
        }
        return sb.toString();
    }

    public String winners(List<String> winners) {
        return "최종 우승자 : " + String.join(", ", winners);
    }

    private static String repeatDash(int position) {
        return "-".repeat(position);
    }
}
