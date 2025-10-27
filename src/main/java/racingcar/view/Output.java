package racingcar.view;

import java.util.List;
import racingcar.model.Car;

public class Output {

    private static final String PROGRESS_SYMBOL = "-";
    private static final String RESULT_OUTPUT_MESSAGE = "실행 결과";
    private static final String FINAL_WINNERS_OUTPUT_MESSAGE = "최종 우승자";

    public void printResult() {
        System.out.println();
        System.out.println(RESULT_OUTPUT_MESSAGE);
    }

    public void printRacingResult(List<Car> cars) {
        cars.forEach(this::printCarProgress);
        System.out.println();
    }

    private void printCarProgress(Car car) {
        String progress = PROGRESS_SYMBOL.repeat(car.getDistance());
        System.out.println(car.getName() + " : " + progress);
    }

    public void printFinalWinners(List<String> winners) {
        System.out.print(FINAL_WINNERS_OUTPUT_MESSAGE + " : " + String.join(", ", winners));
    }
}
